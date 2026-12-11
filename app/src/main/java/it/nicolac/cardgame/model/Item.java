package it.nicolac.cardgame.model;

import java.util.function.Consumer;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor
public class Item {


    private final String internalId;
    private final String name;
    private final String sprite;
    private final String description;

    
    public Consumer<Card> effect;

    public void useItem(Card target) {
        if(effect != null) {
            effect.accept(target);
        }
    }
    
    @Override
    public String toString() {
        return "Item{" +
                "internalId='" + internalId + '\'' +
                ", name='" + name + '\'' +
                ", sprite='" + sprite + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
