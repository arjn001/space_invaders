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

        //  Added predefined bullet options
        predefinedBullets = new ArrayList<>();
        predefinedBullets.add(new BulletType("Bullet1", "/spaceinvaders/resources/images/BulletImage1.png", 10, 10));
        predefinedBullets.add(new BulletType("Bullet2", "/spaceinvaders/resources/images/BulletImage2.png", 12, 12));
        predefinedBullets.add(new BulletType("Bullet3", "/spaceinvaders/resources/images/BulletImage3.png", 8, 8));

        for (BulletType type : predefinedBullets) {
            add(createBulletMenuItem(type.getName(), type));
        }

        add(createCustomBulletMenuItem());
    }

    private JMenuItem createBulletMenuItem(String name, BulletType bulletType) {
        JMenuItem menuItem = new JMenuItem(name);
        menuItem.addActionListener(e -> {
            game.setBulletType(bulletType);
           // JOptionPane.showMessageDialog(null, "Selected: " + name, "Bullet Type Changed", JOptionPane.INFORMATION_MESSAGE);
        });
        return menuItem;
    }


    private JMenuItem createCustomBulletMenuItem() {

        JMenuItem menuItem = new JMenuItem("Custom Bullet");

        menuItem.addActionListener(e -> {

            String url = JOptionPane.showInputDialog("Enter URL for bullet image:");

            if (url != null && !url.isEmpty()) {

                BulletType customBullet = new BulletType("Custom Bullet", url, 10, 10);

                game.setBulletType(customBullet);

                JOptionPane.showMessageDialog(null, "Custom Bullet Loaded", "Bullet Type Changed", JOptionPane.INFORMATION_MESSAGE);

            }

        });

        return menuItem;

    }


    public static class BulletType {
        private final String name;
        private final String imagePath;
        private final int width;
        private final int height;

        public BulletType(String name, String imagePath, int width, int height) {
            this.name = name;
            this.imagePath = imagePath;
            this.width = width;
            this.height = height;
        }

        public String getName() {
            return name;
        }

        public String getImagePath() {
            return imagePath;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }


}
