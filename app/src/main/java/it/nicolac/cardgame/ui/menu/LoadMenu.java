package it.nicolac.cardgame.ui.menu;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.Player;
import it.nicolac.cardgame.repository.SaveRepository;
import it.nicolac.cardgame.util.UIUtils;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class LoadMenu {

    private SaveRepository saveRepository;

    private static final Dimension d = Toolkit.getDefaultToolkit().getScreenSize();

    private static final int WIDTH = d.width / 2;
    private static final int HEIGHT = d.height / 2;

    private JFrame frame;
    public LoadMenu() {
        this.saveRepository = SaveRepository.getInstance();

        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("Esame OOP - Menu di caricamento");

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
            try {
                App.setPlayer(new Player(SaveRepository.getInstance().load()));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("Carica partita button clicked!");
            new MainMenu(frame);
        } else {
            saveRepository.createNewSave();
            new MainMenu(frame);
            System.out.println("No save file found.");
        }
    }

    public void handleExitClick(ActionEvent e) {
        if(UIUtils.confirmExit((Component) e.getSource())) {
            App.shutdown();
        } 
    }
}
