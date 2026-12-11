package it.nicolac.cardgame.ui.windows;

import javax.swing.JFrame;

import it.nicolac.cardgame.model.Item;
import it.nicolac.cardgame.ui.components.ItemComponent;

public class ItemWindow extends JFrame {
    
    public ItemWindow(Item item, int quantity) {
        setTitle(item.getName());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(350,600);
        setLocationRelativeTo(null);
        setResizable(false);

        add(new ItemComponent(item, quantity));
    }
}
