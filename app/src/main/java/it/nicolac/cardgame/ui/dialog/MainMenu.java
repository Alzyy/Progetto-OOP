package it.nicolac.cardgame.ui.dialog;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import it.nicolac.cardgame.repository.SaveRepository;

import java.awt.*;
import java.awt.event.ActionEvent;

public class MainMenu {

    private static SaveRepository saveRepository;

    private static final Dimension d = Toolkit.getDefaultToolkit().getScreenSize();

    public MainMenu(SaveRepository saveRepository) {
        MainMenu.saveRepository = saveRepository;

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Esame OOP - Menù principale");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(d.width / 2 ,d.height / 2);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
            JButton newGameButton = new JButton("Nuova partita");
            JButton loadGameButton = new JButton("Carica partita");
            JButton exitButton = new JButton("Esci");

            loadGameButton.addActionListener(MainMenu::handleLoadGameClick);
            exitButton.addActionListener(MainMenu::handleExitClick);

            newGameButton.addActionListener(MainMenu::handleNewGameClick);
        });
    }
    

    public static void handleNewGameClick(ActionEvent e) {
        
    }

    public static void handleLoadGameClick(ActionEvent e) {
        if(saveRepository.doesSaveExist()) {
            // Handle the "Carica partita" button click event
            System.out.println("Carica partita button clicked!");
        } else {
            System.out.println("No save file found.");
        }
    }

    public static void handleExitClick(ActionEvent e) {
        // Handle the "Esci" button click event
        System.out.println("Esci button clicked!");
        System.exit(0);
    }
}
