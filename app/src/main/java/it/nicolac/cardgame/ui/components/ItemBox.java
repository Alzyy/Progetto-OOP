
package it.nicolac.cardgame.ui.components;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

import it.nicolac.cardgame.model.Item;
import it.nicolac.cardgame.ui.windows.ItemWindow;
import it.nicolac.cardgame.util.ImageCache;

public class ItemBox extends JComponent {

    private final Item item;
    private final Image image;
    private boolean hovered = false;

    public ItemBox(Item item, int quantity) {
        this.item = item;

        ImageIcon icon = new ImageIcon(
            ImageCache.getImage(item.getSprite())
        );

        image = icon.getImage().getScaledInstance(
            90, 90, Image.SCALE_SMOOTH
        );

        setPreferredSize(new Dimension(120, 140));
        setToolTipText(item.getName());

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                hovered = true;
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                hovered = false;
                setCursor(Cursor.getDefaultCursor());
                repaint();
            }

            @Override 
            public void mouseClicked(MouseEvent evt) {
                if (evt.getButton() == MouseEvent.BUTTON1) {
                    ItemWindow itemWindow = new ItemWindow(item, quantity);
                    itemWindow.setVisible(true);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // bg
        g.setColor(hovered ? Color.LIGHT_GRAY : Color.WHITE);
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

        // bordo
        g.setColor(Color.LIGHT_GRAY);
        g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

        g.drawImage(image, (getWidth() - image.getWidth(this)) / 2, 10, this); // qua prendiamo la larghezza del component e facciamo - la larghezza dell'immagine, così la centriamo

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 12));

        FontMetrics fm = g.getFontMetrics();
        String name = item.getName();

        int x = (getWidth() - fm.stringWidth(name)) / 2; // è la coordinata x per centrare il testo, perchè getwidth ti da la larghezza del component, 
        // e fm sono le informazioni sul font, quindi stringwidth ti da la larghezza del testo, 
        // e quindi sottraendo la larghezza del testo dalla larghezza del component e dividendo per 2 ottieni la coordinata x per centrare il testo
        g.drawString(name, x, 120);
    }

}
