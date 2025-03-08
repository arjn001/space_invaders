package spaceinvaders.menu_bar;


import javax.swing.*;
import spaceinvaders.ImageSelection;

public class ShooterMenu extends JMenu{
    
    private final ImageSelection imageSelection;

    public ShooterMenu(ImageSelection imageSelection) {
        super("Shooter Image");
        this.imageSelection = imageSelection;

        // ✅ Added predefined shooter image options
        add(createShooterMenuItem("Shooter 1", "/spaceinvaders/resources/images/ShooterImage1.png"));
        add(createShooterMenuItem("Shooter 2", "/spaceinvaders/resources/images/ShooterImage2.png"));
        add(createShooterMenuItem("Shooter 3", "/spaceinvaders/resources/images/ShooterImage3.png"));
    }



}   
