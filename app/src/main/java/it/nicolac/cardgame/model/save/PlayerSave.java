package it.nicolac.cardgame.model.save;

import java.util.List;

public record PlayerSave(List<CardSave> cardSaves, List<String> itemIds) {
    
}