package it.nicolac.cardgame.exceptions.cards;

public class CardNotFoundException extends RuntimeException {

    public CardNotFoundException(String cardName) {
        super("Card with name " + cardName + " not found!");
    }
    
}
