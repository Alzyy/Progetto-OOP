package it.nicolac.cardgame.exceptions.inventory;

public class InventoryFullException extends RuntimeException{

    public InventoryFullException() {
        super("Your inventory is full!");
    }
    
}
