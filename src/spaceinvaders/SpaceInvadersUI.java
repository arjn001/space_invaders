package spaceinvaders;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

import spaceinvaders.menu_bar.BulletMenu;
import spaceinvaders.menu_bar.BulletMenu.BulletType; //  Use BulletType inside BulletMenu
import spaceinvaders.menu_bar.GameMenuBar;

public class SpaceInvadersUI extends JPanel implements ActionListener, KeyListener {

    private Image currentBulletImage; //  Stores selected bullet image

    private final MusicPlayer musicPlayer;

    private final Timer timer;
    public ArrayList<InvaderBox> invaderboxes;
    public ArrayList<Bullet> bullets;
    public Random random;
    public boolean moveLeft, moveRight;
    private final ListenerActions listenerActions;
    public final ImageSelection imageSelection;
    private final PaintingActions paintingActions;
    private int shooter_width = 50;
    private int shooter_height = 60;
    private int shooter_X_Coordinate = 200;

        //  Added BulletType variable to track the current bullet type
    private BulletType currentBulletType;


    // Constructor
    public SpaceInvadersUI(JFrame frame) {
        //
        timer = new Timer(20, this); // 20ms delay for smoother animations
        invaderboxes = new ArrayList<>(); // Need to describe what ArrayList<> is.
        bullets = new ArrayList<>();
        random = new Random();
        moveLeft = false;
        moveRight = false;
        listenerActions = new ListenerActions();
        imageSelection = new ImageSelection();
        paintingActions = new PaintingActions();

        //  Set default bullet type (prevents null errors)
        currentBulletType = new BulletType("Default", "/spaceinvaders/resources/bullets/default.png", 10, 10);

        // Set images
        imageSelection.setGameImages();

        //
        musicPlayer = new MusicPlayer();

        //  Integrated GameMenuBar with all menus
        GameMenuBar menuBar = new GameMenuBar(imageSelection, this, musicPlayer);
        frame.setJMenuBar(menuBar);

        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    //adding refreshgame

    public void refreshGame() {
        repaint(); //  Forces the game screen to update with new images
    }

    @Override
    // Perhaps change this to specifically look for timer event or move all code to
    // ListenerActions and add overloading
    public void actionPerformed(ActionEvent e) {
        listenerActions.updatePositions(this);
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        listenerActions.keyPressed(e, this);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        listenerActions.keyReleased(e, this);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used. Not providing an implementation Violates Integration Segregation
        // Principle
        // Could be used for character keys.
    }

    @Override
    // Let's move these methods into a separate PaintUI class
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);

        // Draw shooter (rectangle)
        paintingActions.drawShooter(g, this);

        // Draw falling invaderboxes (as images)
        paintingActions.drawInvaders(g, invaderboxes, imageSelection.getInvaderImage(), this);

        // Draw bullets (bullets)
        paintingActions.drawBullets(g, bullets, currentBulletImage, this);
    }

    public int getShooterWidth() {
        return (shooter_width);
    }

    public int getShooterHeight() {
        return (shooter_height);
    }

    public int getShooter_X_Coordinate() {
        return (shooter_X_Coordinate);
    }

    public void setShooter_X_Coordinate(int shooter_X) {
        shooter_X_Coordinate = shooter_X;
    }


    //  ADDED: Set the bullet type from BulletMenu.java
    public void setBulletType(BulletMenu.BulletType bulletType) {
        this.currentBulletImage = imageSelection.loadImage(bulletType.getImagePath()); //  Use imageSelection to load images
        repaint(); //  Refresh the game after bullet change
    }


    public BulletType getCurrentBulletType() {
        return currentBulletType;
    }

    // These are the characters or objects used in the game. Create a shooter class
    // thing.

    // Inner class representing falling invaderboxes
    public class InvaderBox {
        int x, y, size;

        public InvaderBox(int x, int y, int size) {
            this.x = x;
            this.y = y;
            this.size = size;
        }
    }

    // Inner class representing bullets (bullets)
    // Look for Java bullet class
    public class Bullet {
        int x, y, width, height;

        public Bullet(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
}

public MusicPlayer getMusicPlayer() {
    return musicPlayer;
}


}
