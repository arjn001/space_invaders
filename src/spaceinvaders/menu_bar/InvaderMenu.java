package spaceinvaders.menu_bar;

import javax.swing.*;
import spaceinvaders.ImageSelection;
import spaceinvaders.SpaceInvadersUI;


public class InvaderMenu extends JMenu{
    
    
    private final ImageSelection imageSelection;
    private final SpaceInvadersUI game;

    public InvaderMenu(ImageSelection imageSelection, SpaceInvadersUI game) {
        super("Invader Image");
        this.imageSelection = imageSelection;
        this.game = game;

        //  Added predefined invader image options
        add(createInvaderMenuItem("Invader 1", "/spaceinvaders/resources/images/InvaderImage1.png"));
        add(createInvaderMenuItem("Invader 2", "/spaceinvaders/resources/images/InvaderImage2.png"));
        add(createInvaderMenuItem("Invader 3", "/spaceinvaders/resources/images/InvaderImage3.png"));

        //custom invader menu
        add(createCustomInvaderMenuItem());

    }

    private JMenuItem createInvaderMenuItem(String name, String imagePath) {
        JMenuItem menuItem = new JMenuItem(name);
        menuItem.addActionListener(e -> {
            imageSelection.setInvaderImage(imagePath);
            game.refreshGame();
            JOptionPane.showMessageDialog(null, "Selected: " + name, "Invader Image Changed", JOptionPane.INFORMATION_MESSAGE);
        });
        return menuItem;
    }

    private JMenuItem createCustomInvaderMenuItem() {
        JMenuItem menuItem = new JMenuItem("Custom Invader");
        menuItem.addActionListener(e -> {
            String url = JOptionPane.showInputDialog("Enter URL for invader image:");
            if (url != null && !url.isEmpty()) {
                imageSelection.setInvaderImage(url);
                game.refreshGame();
                JOptionPane.showMessageDialog(null, "Custom Invader Loaded", "Invader Image Changed", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        return menuItem;
    }


}
