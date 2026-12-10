package it.nicolac.cardgame.ui.windows;

import javax.swing.JFrame;

import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.ui.components.CardComponent;

public class CardWindow extends JFrame {

    public CardWindow(Card card) {
        setTitle(card.getName());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(350,600);
        setLocationRelativeTo(null);
        setResizable(false);

        add(new CardComponent(card));
    }
    
}
