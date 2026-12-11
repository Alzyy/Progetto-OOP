package it.nicolac.cardgame.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.save.CardSave;
import it.nicolac.cardgame.model.save.PlayerSave;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor 
public class Player {

    
    private final ArrayList<Card> cards;
    private final HashMap<String, Integer> items;
    
    public void addCard(Card card) {
        if(!hasCard(card.getName())) {
            cards.add(card);
        }
    }

    public void removeCard(Card card) {
        cards.remove(card);
    }

    public void removeItem(Item item, int quantity) {
        App.LOGGER.info("Removing item: " + item.getName() + " x" + quantity);
        if(!hasItem(item.getInternalId())) {
            return;
        }
        App.LOGGER.info("Current quantity: " + items.get(item.getInternalId()));
        int currentQuantity = items.get(item.getInternalId());
        if(currentQuantity <= quantity) {
            items.remove(item.getInternalId());
        } else {
            items.put(item.getInternalId(), currentQuantity - quantity);
        }
    }

    public boolean hasCard(String name) {
        return cards.stream().anyMatch(c -> c.getName().equals(name));
    }

    public boolean hasItem(String internalId) {
        return items.containsKey(internalId);
    }

    @SuppressWarnings("null")
    public Player(PlayerSave playerSave) {
        this.cards = new ArrayList<>(playerSave.cardSaves().stream().map(CardSave::toCard).toList());
        this.items = new HashMap<>(playerSave.items());
    }

    public boolean addItem(Item item) {
        if(hasItem(item.getInternalId())) {
            items.compute(item.getInternalId(), (k, v) -> v + 1);
            return true;
        }
        items.put(item.getInternalId(), 1);
        return true;
    }

    public boolean consumeItem(String internalId) {
        if(!hasItem(internalId)) {
            return false;
        }
        items.computeIfPresent(internalId, (k, v) -> v - 1);
        if(items.get(internalId) <= 0) {
            items.remove(internalId);
        }
        return true;
    }


    

    public PlayerSave toPlayerSave() {
        List<CardSave> cards = new ArrayList<>();
        for (Card card : this.cards) {
            cards.add(card.toCardSave());
        }
        return new PlayerSave(cards, items);
    }



}
