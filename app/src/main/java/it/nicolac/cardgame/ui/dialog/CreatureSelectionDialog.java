package it.nicolac.cardgame.ui.dialog;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.concurrent.CompletableFuture;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.ui.components.CardBox;

public class CreatureSelectionDialog {
 

    private CreatureSelectionDialog() {}

    public static CompletableFuture<Card> getSelectedCard() {
        CompletableFuture<Card> cf = new CompletableFuture<>();
        JPanel cardPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        for (Card card : App.getPlayer().getCards()) {
            CardBox box = new CardBox(card);

            for (MouseListener mouseListeners : box.getMouseListeners()) { 
                box.removeMouseListener(mouseListeners);
            }
            
            box.setCursor(Cursor.getDefaultCursor());

            box.addMouseListener(new MouseAdapter() {
                @Override 
                public void mouseClicked(MouseEvent e) {
                    Component comp = (Component) e.getSource();
                    JFrame frame = (JFrame) SwingUtilities.getRoot(comp);
                    cf.complete(card);
                    frame.dispose();
                }

                @Override
                public void mouseEntered(MouseEvent evt) {
                    box.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent evt) {
                    box.setCursor(Cursor.getDefaultCursor());
                }
            });
            cardPanel.add(box);
        }
        
        JScrollPane scrollPane = new JScrollPane(cardPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    
        JFrame cardFrame = new JFrame("Scegli una carta");
        cardFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        cardFrame.setSize(800, 600);
        cardFrame.setLocationRelativeTo(null);
        cardFrame.add(scrollPane);
        cardFrame.setVisible(true);
    
        return cf;
    }
}
