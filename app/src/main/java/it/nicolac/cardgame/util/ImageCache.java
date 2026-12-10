package it.nicolac.cardgame.util;

import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

public class ImageCache {
    

    private static final Map<String, Image> CACHE = new HashMap<>();


    public static Image getImage(String path) {
        if(CACHE.containsKey(path)) {
            return CACHE.get(path);
        } else {
            Image image = UIUtils.imageFromStringPath(path);
            CACHE.put(path, image);
            return image;
        }
    }
}
