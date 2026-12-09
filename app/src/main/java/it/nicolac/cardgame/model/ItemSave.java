package it.nicolac.cardgame.model;

import java.util.concurrent.atomic.AtomicInteger;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ItemSave {
    public Item item;
    public AtomicInteger quantity = new AtomicInteger(0); 
}
