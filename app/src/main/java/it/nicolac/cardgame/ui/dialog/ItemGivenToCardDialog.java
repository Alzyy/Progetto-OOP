package it.nicolac.cardgame.ui.dialog;

import java.awt.Component;

import javax.swing.JOptionPane;

public class ItemGivenToCardDialog {
    
    private ItemGivenToCardDialog() {
    }

    public static void showDialog(Component parent, String itemName, String cardName) {
        JOptionPane.showMessageDialog(parent, String.format("Hai dato 1x %s alla carta %s", itemName, cardName));
    }
}
