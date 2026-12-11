package it.nicolac.cardgame.ui.components;

import java.awt.*;

import javax.swing.*;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.Item;
import it.nicolac.cardgame.ui.dialog.CreatureSelectionDialog;
import it.nicolac.cardgame.ui.dialog.ItemGivenToCardDialog;
import it.nicolac.cardgame.util.ImageCache;

public class ItemComponent extends JPanel {
     
    public ItemComponent(Item item, int quantity) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        add(Box.createHorizontalStrut(15));

        ImageIcon icon = new ImageIcon(ImageCache.getImage(item.getSprite()));
        Image img = icon.getImage().getScaledInstance(64, 64,Image.SCALE_SMOOTH);
        

        JLabel image = new JLabel(new ImageIcon(img));
        image.setAlignmentX(CENTER_ALIGNMENT);


        JLabel itemName = new JLabel(item.getName());
        itemName.setAlignmentX(CENTER_ALIGNMENT);


        JLabel descriptionLabel = new JLabel(item.getDescription());
        descriptionLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel quantityLabel = new JLabel("Quantità: x" + String.valueOf(quantity) );
        quantityLabel.setAlignmentX(CENTER_ALIGNMENT);

        JButton giveButton = new JButton("Dai a creatura");
        giveButton.addActionListener((e) -> giveItemToCreature(item));
        giveButton.setAlignmentX(CENTER_ALIGNMENT);
        
        add(image);
        add(Box.createHorizontalStrut(12));
        add(itemName);
        add(Box.createHorizontalStrut(12));
        add(descriptionLabel);
        add(Box.createHorizontalStrut(12));
        add(quantityLabel);
        add(Box.createHorizontalStrut(12));
        add(giveButton);
    }

    private void giveItemToCreature(Item item) {
        CreatureSelectionDialog.getSelectedCard().thenAccept((c) -> {
            c.addItem(item);
            App.getPlayer().removeItem(item, 1);
            Component comp = (Component) SwingUtilities.getRoot(this);
            JFrame frame = (JFrame) SwingUtilities.getRoot(comp);
            frame.dispose();
            ItemGivenToCardDialog.showDialog(frame, item.getName(), c.getName());
        });
    }
    
}
