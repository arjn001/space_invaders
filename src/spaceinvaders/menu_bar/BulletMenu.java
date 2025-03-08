package spaceinvaders.menu_bar;

import javax.swing.*;
import spaceinvaders.SpaceInvadersUI;
import java.util.ArrayList;
import java.util.List;



public class BulletMenu extends JMenu{
    
    private final SpaceInvadersUI game;
    private final List<BulletType> predefinedBullets;


    public BulletMenu(SpaceInvadersUI game) {
        super("Bullet Type");
        this.game = game;

        // ✅ Added predefined bullet options
        predefinedBullets = new ArrayList<>();
        predefinedBullets.add(new BulletType("Bullet1", "/spaceinvaders/resources/images/BulletImage1.png", 10, 10));
        predefinedBullets.add(new BulletType("Bullet2", "/spaceinvaders/resources/images/BulletImage2.png", 12, 12));
        predefinedBullets.add(new BulletType("Bullet3", "/spaceinvaders/resources/images/BulletImage3.png", 8, 8));

        for (BulletType type : predefinedBullets) {
            add(createBulletMenuItem(type.getName(), type));
        }
    }

    private JMenuItem createBulletMenuItem(String name, BulletType bulletType) {
        JMenuItem menuItem = new JMenuItem(name);
        menuItem.addActionListener(e -> {
            game.setBulletType(bulletType);
            JOptionPane.showMessageDialog(null, "Selected: " + name, "Bullet Type Changed", JOptionPane.INFORMATION_MESSAGE);
        });
        return menuItem;
    }



}
