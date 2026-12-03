package it.nicolac.cardgame.model.save;

import java.util.List;

public record CardSave(String cardId, int level, long exp, int currentHealth, List<String> itemIds) {
    
}
