package spaceinvaders.menu_bar;

import javax.swing.*;
import java.io.InputStream;
import spaceinvaders.MusicPlayer;


public class MusicMenu extends JMenu{
    
    private final MusicPlayer musicPlayer;


    public MusicMenu(MusicPlayer musicPlayer) {
        super("Music");
        this.musicPlayer = musicPlayer;

        //  Added predefined music options
        add(createMusicMenuItem("Quack_Quack", "/spaceinvaders/resources/music/Music1.wav"));
        add(createMusicMenuItem("BulletShooting", "/spaceinvaders/resources/music/Music2.wav"));
        add(createMusicMenuItem("AnotherBulletShooting", "/spaceinvaders/resources/music/Music3.wav"));
    }

    
}
