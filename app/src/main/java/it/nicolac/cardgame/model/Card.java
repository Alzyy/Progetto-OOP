package it.nicolac.cardgame.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

import it.nicolac.cardgame.exceptions.inventory.InventoryFullException;
import it.nicolac.cardgame.model.enums.CardRarity;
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

    private HashMap<String, ItemSave> items;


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
        if(items.size() == 4) {
            throw new InventoryFullException();
        }

        items.compute(item.getInternalId(), (k, v) -> {
            if(v == null) {
                return new ItemSave(item, new AtomicInteger(1));
            } else {
                v.getQuantity().incrementAndGet();
                return v;
            }
        });
    }


    public void useItem(String itemId, int quantity) {
        ItemSave itemSave = items.get(itemId);
        if(itemSave == null || itemSave.getQuantity().get() < quantity) {
            throw new IllegalArgumentException("Not enough items or item not found");
        }

        itemSave.getQuantity().addAndGet(-quantity);

        if(itemSave.getQuantity().get() <= 0) {
            items.remove(itemId);
        }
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
}
