package it.nicolac.cardgame.service;

import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.model.Combat;
import it.nicolac.cardgame.model.Item;
import it.nicolac.cardgame.repository.CardRepository;
import it.nicolac.cardgame.repository.ItemRepository;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class CombatService {
    

    private Combat currentCombat = null;

    public CombatService() {
    }


    public void startCombatAndWait(Card playerCard, Card enemyCard) {
        Card opponent = getCardForCombat(playerCard);

        useItems(playerCard);
        useItems(enemyCard);


        UUID combatUUID = UUID.randomUUID();
        currentCombat = new Combat(combatUUID, enemyCard, opponent);
        while(currentCombat.getWinner() == null) {
            currentCombat.attack();
        }
    }



    public Card getCardForCombat(Card card) {
        Card opponent = null;
        while(opponent == null || opponent.getName().equals(card.getName())) {
            opponent = CardRepository.getInstance().getRandomCardByRarity(card.getRarity());
        }
    
        opponent.setLevel(calculateLevelForCombat(opponent));
        opponent.setHealth(calculateHealthForCombat(opponent));
        opponent.setAtk(calculateAttackForCombat(opponent));
        opponent.setDef(calculateDefenseForCombat(opponent));

        List<Item> randomItems = getRandomItemsForCombat(card);

        for(Item i : randomItems) {
            opponent.addItem(i);
        }

        return opponent;
    }


    private void useItems(Card card) {
        for(Map.Entry<String, Integer> entry : card.getItems().entrySet()) {
            ItemRepository.getInstance().getItemByID(entry.getKey()).ifPresent((item) -> {
                if(entry.getKey().equalsIgnoreCase("health_potion")) return; 
                card.useItem(entry.getKey(),entry.getValue());
            });
        } 
    }
    private int calculateLevelForCombat(Card card) {
        int level = card.getLevel();
        int randomAdjustment = ThreadLocalRandom.current().nextInt(-1,2); // Random adjustment between -1 and +1
        return Math.max(0, level + randomAdjustment);
    }

    private int calculateHealthForCombat(Card card) {
        int baseHealth = card.getHealth();
        int randomAdjustment = ThreadLocalRandom.current().nextInt(-5,6); // Random adjustment between -5 and +5
        return Math.max(1, baseHealth + randomAdjustment);
    }  
    private int calculateAttackForCombat(Card card) {
        int baseAttack = card.getAtk();
        int randomAdjustment = ThreadLocalRandom.current().nextInt(-2,3); // Random adjustment between -2 and +2
        return Math.max(1, baseAttack + randomAdjustment);
    }

    private int calculateDefenseForCombat(Card card) {
        int baseDefense = card.getDef();
        int randomAdjustment = ThreadLocalRandom.current().nextInt(-2,3); // Random adjustment between -2 and +2
        return Math.max(1, baseDefense + randomAdjustment);
    }

    private List<Item> getRandomItemsForCombat(Card card) {
        List<Item> items = new ArrayList<>();
        if(card.getItems().size() == 0) return new ArrayList<>();

        int randomItemQuantity = ThreadLocalRandom.current().nextInt(card.getItems().size());
        for(int i = 0; i < randomItemQuantity; i++) {
            items.add(ItemRepository.getInstance().getRandomItem());
        }

        return items;
    }
}
