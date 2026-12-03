package it.nicolac.cardgame.model;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor 
public class Player {

    
    
    private final ArrayList<Card> cards;
    private final ArrayList<Item> items;
    
}
