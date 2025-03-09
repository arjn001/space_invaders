package spaceinvaders;

import java.awt.*;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ImageSelection {
    private Image shooterImage;
    private Image invaderImage;

    public Image getShooterImage() {
        return shooterImage;
    }

    public Image getInvaderImage() {
        return invaderImage;
    }


    //fixing default resource path
    public void setGameImages() {
        shooterImage = loadImage("/spaceinvaders/resources/images/ShooterImage.png");
        invaderImage = loadImage("/spaceinvaders/resources/images/InvaderImage.png");
    }

    public void setShooterImage(String imagePath) {
        shooterImage = loadImage(imagePath);
    }

    public void setInvaderImage(String imagePath) {
        invaderImage = loadImage(imagePath);
    }

    public void setShooterImageFromURL(String url) {
        shooterImage = loadImageFromURL("Shooter", url);
    }

    public void setInvaderImageFromURL(String url) {
        invaderImage = loadImageFromURL("Invader", url);
    }

   // ✅ Removed user prompt for image input
   public Image loadImage(String path) {
    try {
        if (path.startsWith("http")) {
            return ImageIO.read(new URL(path));
        } else {
            return ImageIO.read(getClass().getResource(path));
        }
    } catch (Exception e) {
        GameExceptions.showImageError("Game", path, e);
    }
    return null;
}


private static Image loadImageFromURL(String imageType, String imageUrl) {
    if (imageUrl != null && !imageUrl.isEmpty()) {
        try {
            return ImageIO.read(new URL(imageUrl));
        } catch (MalformedURLException e) {
            GameExceptions.showErrorDialog("Invalid URL for " + imageType + " image: " + e.getMessage());
        } catch (IOException e) {
            GameExceptions.showErrorDialog("Failed to load " + imageType + " image: " + e.getMessage());
        }
    }
    return null;
}



}
