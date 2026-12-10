package it.nicolac.cardgame.ui.components;

import javax.swing.*;
import java.awt.*;

import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.util.ImageCache;

public class CardComponent extends JPanel {

    Card card;

    public CardComponent(Card card) {
        this.card = card;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        add(Box.createHorizontalStrut(12));

        ImageIcon icon = new ImageIcon(ImageCache.getImage(card.getSprite()));
        Image image = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        
        JLabel imageLabel = new JLabel(new ImageIcon(image));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel(card.getName());
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descriptionLabel = new JLabel("<html><body style='width: 200px'>" + card.getDescription() + "</body></html>");
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel rarityLabel = new JLabel("Rarity: " + card.getRarity().toString());
        rarityLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel healthLabel = new JLabel("Health: " + card.getHealth() + "/" + card.getMaxHealth());
        healthLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel levelLabel = new JLabel("Level: " + card.getLevel());
        levelLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel expLabel = new JLabel("EXP: " + card.getExp());
        expLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel atkLabel = new JLabel("ATK: " + card.getAtk());  
        atkLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel defLabel = new JLabel("DEF: " + card.getDef());
        defLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel itemsLabel = new JLabel("Items: " + card.getItems().toString());
        itemsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(imageLabel);
        add(Box.createHorizontalStrut(12));
        add(nameLabel);
        add(Box.createHorizontalStrut(12));
        add(descriptionLabel);
        add(Box.createHorizontalStrut(12));
        add(rarityLabel);
        add(Box.createHorizontalStrut(12));
        add(healthLabel);
        add(Box.createHorizontalStrut(12));
        add(levelLabel);
        add(Box.createHorizontalStrut(12));
        add(expLabel);
        add(Box.createHorizontalStrut(12));
        add(atkLabel);
        add(Box.createHorizontalStrut(12));
        add(defLabel);
        add(Box.createHorizontalStrut(12));
        add(itemsLabel);
    }




    
}
