package it.nicolac.cardgame.util;

import java.awt.Component;
import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.JOptionPane;


public class UIUtils {

    public static Image imageFromStringPath(String path) {
        try(InputStream is = UIUtils.class.getResourceAsStream(path)) {
            return ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean confirmExit(Component parent) {
        int res = JOptionPane.showConfirmDialog(parent, "Sei sicuro di voler uscire?", "Uscita", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return res == JOptionPane.YES_OPTION;
    }
    
}
