package it.nicolac.cardgame.model;

import java.util.HashSet;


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

    private HashSet<Item> items;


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
        this.items = new HashSet<>(4);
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
