package it.nicolac.cardgame.ui.dialog;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MainMenu {




    public MainMenu(JFrame frame) {
        SwingUtilities.invokeLater(() -> {
            frame.getContentPane().removeAll();
            frame.repaint();
            JPanel mainPanel = new JPanel();
            frame.setTitle("Esame OOP - Scegli un opzione");
            mainPanel.setLayout(new BorderLayout(10,20));

            JButton combatButton = new JButton("Combatti");
            JButton yourCardsButton = new JButton("Le tue carte");
            JButton inventoryButton = new JButton("Inventario");
            JButton exitButton = new JButton("Esci");


            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new BorderLayout(10,20));
            buttonPanel.add(combatButton, BorderLayout.NORTH);
            buttonPanel.add(inventoryButton, BorderLayout.CENTER);
            buttonPanel.add(exitButton, BorderLayout.SOUTH);
            buttonPanel.add(yourCardsButton, BorderLayout.EAST);
            mainPanel.add(buttonPanel, BorderLayout.CENTER);


            combatButton.addActionListener(e -> handleCombatClick(e));
            yourCardsButton.addActionListener(e -> handleYourCardsClick(e));
            inventoryButton.addActionListener(e -> handleInventoryClick(e));
            exitButton.addActionListener(e -> handleExitClick(e));

            frame.add(mainPanel);
            frame.setVisible(true);
        });
    }



    public void handleCombatClick(ActionEvent e) {
    }

    public void handleYourCardsClick(ActionEvent e) {
    }
    
    public void handleInventoryClick(ActionEvent e) {
    }

    public void handleExitClick(ActionEvent e) {
        
        
    }
    
}
