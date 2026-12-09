package it.nicolac.cardgame.model.save;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

import it.nicolac.cardgame.exceptions.cards.CardNotFoundException;
import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.repository.CardRepository;

public record CardSave(String cardName, int level, long exp, int currentHealth, HashMap<String, Integer> itemIds) {
    

    public Card toCard() {
        AtomicReference<Card> card = new AtomicReference<>();
        CardRepository.getInstance().getCardByName(cardName).ifPresentOrElse((c) -> {
            c.setLevel(level);
            c.setExp(exp);
            c.setHealth(currentHealth);
            c.getItems().putAll(itemIds);
            card.set(c);
        }, () -> {
            throw new CardNotFoundException(cardName);
        });;
        return card.get();
    }
}
