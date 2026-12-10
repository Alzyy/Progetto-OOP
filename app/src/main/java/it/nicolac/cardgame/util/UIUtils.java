package it.nicolac.cardgame.util;

import java.awt.Image;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

public class UIUtils {

    public static Image imageFromStringPath(String path) {
        try(InputStream is = UIUtils.class.getResourceAsStream(path)) {
            return ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
