package spaceinvaders.menu_bar;

import javax.swing.*;
import spaceinvaders.ImageSelection;
import spaceinvaders.SpaceInvadersUI;
import spaceinvaders.MusicPlayer;

public class GameMenuBar extends JMenuBar {
    public GameMenuBar(ImageSelection imageSelection, SpaceInvadersUI game, MusicPlayer musicPlayer) { // ✅ Added MusicPlayer
        add(new ShooterMenu(imageSelection));
        add(new InvaderMenu(imageSelection, game));
        add(new BulletMenu(game));
        add(new MusicMenu(musicPlayer)); 
    }
}
