package it.nicolac.cardgame.ui.inventory;


import javax.swing.JFrame;
import javax.swing.SwingUtilities;


public class InventoryUI {

    public InventoryUI(JFrame frame) {

        SwingUtilities.invokeLater(() -> {
            frame.getContentPane().removeAll();
            frame.repaint();
            frame.setTitle("Esame OOP - Inventario");

            frame.setVisible(true);
        });
    }


    
}
