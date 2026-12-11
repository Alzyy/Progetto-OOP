package it.nicolac.cardgame.model;

import java.util.HashMap;

import it.nicolac.cardgame.exceptions.inventory.InventoryFullException;
import it.nicolac.cardgame.exceptions.inventory.ItemNotFound;
import it.nicolac.cardgame.model.enums.CardRarity;
import it.nicolac.cardgame.model.save.CardSave;
import it.nicolac.cardgame.repository.ItemRepository;
import lombok.Data;

@Data 
public class Card {

    private final String sprite;
    private final String name;
    private final String description;
    private final CardRarity rarity;
    private final int maxHealth;

    private int health;
    private int level;
    private long exp;

    private int atk;
    private int def;

    private HashMap<String, Integer> items;


    public Card(String spriteLoc, String name, String description, CardRarity rarity, int health, int level, long exp, int atk, int def) {
        this.sprite = spriteLoc;
        this.name = name;
        this.description = description;
        this.rarity = rarity;
        this.health = health;
        this.maxHealth = health;
        this.level = level;
        this.exp = exp;
        this.atk = atk;
        this.def = def;
        this.items = new HashMap<>(4);
    }


    public void addItem(Item item) {
        if(!items.containsKey(item.getInternalId()) && items.size() >= 4) {
            throw new InventoryFullException();
        }

        items.compute(item.getInternalId(), (k, v) -> {
            if(v == null) {
                return 1;
            } else {
                return v + 1;
            }
        });
    }


    public void useItem(String itemId, int quantity) {
        Integer current = items.get(itemId);
        if(current == null || current < quantity) {
            throw new IllegalArgumentException("Not enough items or item not found");
        }


        int remaining = current - quantity;
        if (remaining <= 0) {
            items.remove(itemId);
        } else {
            items.put(itemId, remaining);
        }

        ItemRepository.getInstance().getItemByID(itemId).ifPresentOrElse(
            i -> i.useItem(this), 
            () -> { throw new ItemNotFound(itemId); }
        );
    }
    
    @Override 
    public String toString() {
        return "Card{" +
                "sprite=" + sprite +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", rarity=" + rarity +
                ", health=" + health +
                ", maxHealth=" + maxHealth +
                ", level=" + level +
                ", exp=" + exp +
                ", atk=" + atk +
                ", def=" + def +
                '}';
    }


    public CardSave toCardSave() {
        return new CardSave(name, level, exp, health, items);
    }


    public void addExp(long gainedExp) {
        if(gainedExp <= 0) return;
        this.exp += gainedExp;
        while(this.exp >= calculateExpFromLevel(this.level + 1)) {
            this.level++;
        }
    }

    private long calculateExpFromLevel(int level) {
        long l = level;
        return 5L * l * l + 50L * l + 100L;
    }
}


