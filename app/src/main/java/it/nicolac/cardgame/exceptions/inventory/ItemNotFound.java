package it.nicolac.cardgame.exceptions.inventory;

public class ItemNotFound extends RuntimeException {

    public ItemNotFound(String itemId) {
        super("Item with id " + itemId + " not found!");
    }
}
