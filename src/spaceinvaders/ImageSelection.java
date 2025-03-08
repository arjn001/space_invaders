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

   // ✅ Removed user prompt for image input
   public Image loadImage(String path) {
    try {
        return ImageIO.read(getClass().getResource(path));
    } catch (IOException e) {
        GameExceptions.showImageError("Game", path, e);
    }
    return null;
}
}
