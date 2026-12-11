package it.nicolac.cardgame.ui.menu;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.exceptions.inventory.ItemNotFound;
import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.repository.CardRepository;
import it.nicolac.cardgame.repository.ItemRepository;
import it.nicolac.cardgame.repository.SaveRepository;
import it.nicolac.cardgame.ui.components.CardBox;
import it.nicolac.cardgame.ui.components.ItemBox;
import it.nicolac.cardgame.util.UIUtils;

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
        JPanel cardPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        
        for (Card card : App.getPlayer().getCards()) {
            cardPanel.add(new CardBox(card));
        }

        JScrollPane scrollPane = new JScrollPane(cardPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    
        JFrame cardFrame = new JFrame("Le tue carte");
        cardFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        cardFrame.setSize(800, 600);
        cardFrame.setLocationRelativeTo(null);
        cardFrame.add(scrollPane);
        cardFrame.setVisible(true);
    }
    
    public void handleInventoryClick(ActionEvent e) {
        JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12,12));
        
        for(Map.Entry<String,Integer> entry : App.getPlayer().getItems().entrySet()) {
            ItemRepository.getInstance().getItemByID(entry.getKey()).ifPresentOrElse((i -> {
                itemPanel.add(new ItemBox(i, entry.getValue()));
            }), () -> new ItemNotFound(entry.getKey()));;
        }

        JFrame itemFrame = new JFrame("I tuoi oggetti");
        JScrollPane scrollPane = new JScrollPane(itemPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        itemFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        itemFrame.setSize(800,600);
        itemFrame.setLocationRelativeTo(null);
        itemFrame.add(scrollPane);
        itemFrame.setVisible(true);
    }

    public void handleExitClick(ActionEvent e) {
        if(UIUtils.confirmExit((Component) e.getSource())) {
            App.shutdown();
        } 
    }
    
}
