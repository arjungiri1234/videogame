package spaceinvaders.ui.menus;

import spaceinvaders.GameExceptions;

import javax.imageio.ImageIO;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class ImageSelectionHelper {

    // Load image from resource path or user path/URL
    public static Image loadImage(String path) {
        try {
            if (path.startsWith("http://") || path.startsWith("https://")) {
                return ImageIO.read(new URL(path));
            } else {
                return ImageIO.read(new File(path));
            }
        } catch (MalformedURLException e) {
            GameExceptions.showErrorDialog("Invalid URL: " + path);
        } catch (IOException e) {
            GameExceptions.showErrorDialog("Could not load image: " + path);
        }
        return null;
    }
}
