package spaceinvaders;

import java.awt.*;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ImageSelection {
    private Image shooterImage;
    private Image invaderImage;

     //  store bullet image
    private Image bulletImage; 

    public Image getShooterImage() {
        return shooterImage;
    }

    public Image getInvaderImage() {
        return invaderImage;
    }
        //  getter for bullet image
    public Image getBulletImage() { 
        return bulletImage;
    }

    public void setGameImages() {
        shooterImage = loadImage("shooter", "./resources/ShooterImage.png");
        invaderImage = loadImage("invader", "./resources/InvaderImage.png");
    }

    private static Image loadImage(String imageType, String defaultResourcePath) {
        String imageUrl = JOptionPane.showInputDialog(null,
                "Enter URL for " + imageType + " image (or leave blank for default):");

        // Need to handle case where url is not an image, ie a png or jpeg.
        if (imageUrl != null && !imageUrl.isEmpty()) {
            try {
                URI uri = new URI(imageUrl);
                return ImageIO.read(uri.toURL());
            } catch (IllegalArgumentException e) {
                GameExceptions.showErrorDialog(
                        "Illegal Argument " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (URISyntaxException e) {
                GameExceptions.showErrorDialog(
                        "URL Syntax error for " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (MalformedURLException e) {
                GameExceptions.showErrorDialog(
                        "Malformed URL for " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            } catch (IOException e) {
                GameExceptions.showErrorDialog(
                        "Failed to load " + imageUrl + " : " + e.getMessage()
                                + "\nLoading default image instead");
            }
        }

        // If no URL is provided or URL fails, load the default resource
        try {
            return ImageIO.read(ImageSelection.class.getResource(defaultResourcePath));
        } catch (IOException e) {
            GameExceptions.showErrorDialog("Failed to load default " + imageType + " image: " + e.getMessage());
        }

        return null;
    }

     // Used by ShooterImageMenu and InvaderImageMenu
    public void setCustomShooterImage(String pathOrUrl) {
        Image img = loadImageFromPathOrUrl(pathOrUrl);
        if (img != null) {
            shooterImage = img;
        } else {
            GameExceptions.showErrorDialog("Could not load Shooter image: " + pathOrUrl);
        }
    }

    public void setCustomInvaderImage(String pathOrUrl) {
        Image img = loadImageFromPathOrUrl(pathOrUrl);
        if (img != null) {
            invaderImage = img;
        } else {
            GameExceptions.showErrorDialog("Could not load Invader image: " + pathOrUrl);
        }
    }

    // Placeholder — you will integrate bullet images later
    public void setCustomBulletImage(String pathOrUrl) {
        Image img = loadImageFromPathOrUrl(pathOrUrl);
        if (img != null) {
            // You have not yet modified bullet code, so warn user instead of breaking game
            //GameExceptions.showErrorDialog("Bullet image feature coming soon.");
            bulletImage = img; //  storing bullet image
        } else {
            GameExceptions.showErrorDialog("Could not load Bullet image: " + pathOrUrl);
        }
    }

    // Utility for menus (file OR URL loader)
    private Image loadImageFromPathOrUrl(String pathOrUrl) {
        try {
            if (pathOrUrl.startsWith("http")) {
                return ImageIO.read(new URI(pathOrUrl).toURL());
            } else {
                return ImageIO.read(new java.io.File(pathOrUrl));
            }
        } catch (Exception e) {
            return null;
        }
    }
}
