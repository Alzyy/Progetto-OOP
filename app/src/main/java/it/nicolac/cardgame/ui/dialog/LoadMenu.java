package it.nicolac.cardgame.ui.dialog;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.repository.SaveRepository;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class LoadMenu {

    private static SaveRepository saveRepository;

    private static final Dimension d = Toolkit.getDefaultToolkit().getScreenSize();

    private static final int WIDTH = d.width / 2;
    private static final int HEIGHT = d.height / 2;

    private JFrame frame;
    public LoadMenu() {
        LoadMenu.saveRepository = SaveRepository.getInstance();

        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("Esame OOP - Menù principale");

            frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            frame.setSize(WIDTH ,HEIGHT);
            frame.setLocationRelativeTo(null);
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    App.shutdown();
                    System.exit(0);
                }
            });
            
            JButton newGameButton = new JButton("Nuova partita");
            JButton loadGameButton = new JButton("Carica partita");
            JButton exitButton = new JButton("Esci");


            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));
            buttonPanel.add(newGameButton);
            buttonPanel.add(loadGameButton);
            buttonPanel.add(exitButton);
            
            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BorderLayout());
            mainPanel.add(buttonPanel, BorderLayout.CENTER);
            frame.add(mainPanel);

            loadGameButton.addActionListener(e -> handleLoadGameClick(e));
            exitButton.addActionListener(e -> handleExitClick(e));

            newGameButton.addActionListener(e -> handleNewGameClick(e));
            frame.setVisible(true);


        });
    }
    

    public void handleNewGameClick(ActionEvent e) {
        saveRepository.createNewSave();
        new MainMenu(frame);

    }

    public void handleLoadGameClick(ActionEvent e) {
        if(saveRepository.doesSaveExist()) {
            System.out.println("Carica partita button clicked!");
        } else {
            System.out.println("No save file found.");
        }
    }

    public void handleExitClick(ActionEvent e) {
        App.shutdown();
        System.out.println("Esci button clicked!");
        System.exit(0);
    }
}
