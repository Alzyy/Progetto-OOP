package it.nicolac.cardgame.model.save;

import java.util.HashMap;
import java.util.List;


public record PlayerSave(List<CardSave> cardSaves, HashMap<String, Integer> items) {
    
    @Override 
    public String toString() {
        return "PlayerSave [cardSaves=" + cardSaves + ", items=" + items + "]";
    }
}