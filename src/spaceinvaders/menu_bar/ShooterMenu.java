package spaceinvaders.menu_bar;


import javax.swing.*;
import spaceinvaders.ImageSelection;

public class ShooterMenu extends JMenu{
    
    private final ImageSelection imageSelection;

    public ShooterMenu(ImageSelection imageSelection) {
        super("Shooter Image");
        this.imageSelection = imageSelection;

        //  Added predefined shooter image options
        add(createShooterMenuItem("Shooter 1", "/spaceinvaders/resources/images/ShooterImage1.png"));
        add(createShooterMenuItem("Shooter 2", "/spaceinvaders/resources/images/ShooterImage2.png"));
        add(createShooterMenuItem("Shooter 3", "/spaceinvaders/resources/images/ShooterImage3.png"));

        //customshooter menu
        add(createCustomShooterMenuItem());
    }

    private JMenuItem createShooterMenuItem(String name, String imagePath) {
        JMenuItem menuItem = new JMenuItem(name);
        menuItem.addActionListener(e -> {
            imageSelection.setShooterImage(imagePath);
           // JOptionPane.showMessageDialog(null, "Selected: " + name, "Shooter Image Changed", JOptionPane.INFORMATION_MESSAGE);
        });
        return menuItem;
    }


    private JMenuItem createCustomShooterMenuItem() {
        JMenuItem menuItem = new JMenuItem("Custom Shooter");
        menuItem.addActionListener(e -> {
            String url = JOptionPane.showInputDialog("Enter URL for shooter image:");
            if (url != null && !url.isEmpty()) {
                imageSelection.setShooterImageFromURL(url);
                JOptionPane.showMessageDialog(null, "Custom Shooter Loaded", "Shooter Image Changed", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        return menuItem;
    }



}   
