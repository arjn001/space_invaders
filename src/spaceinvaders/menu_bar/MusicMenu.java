package spaceinvaders.menu_bar;

import javax.swing.*;


import java.awt.Desktop;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;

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


        //custom menu
        add(createCustomMusicMenuItem());
        
        //stopping music
        add(createStopMusicMenuItem());



    }

    private JMenuItem createMusicMenuItem(String name, String resourcePath) {
        JMenuItem menuItem = new JMenuItem(name);
        menuItem.addActionListener(e -> {
            try (InputStream musicStream = getClass().getResourceAsStream(resourcePath)) {
                if (musicStream == null) {
                    JOptionPane.showMessageDialog(null, "File not found: " + resourcePath, "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                musicPlayer.playMusic(musicStream);
                // JOptionPane.showMessageDialog(null, "Now Playing: " + name, "Music Changed", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error loading music: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        return menuItem;
    }

    private JMenuItem createCustomMusicMenuItem() {
        JMenuItem menuItem = new JMenuItem("Custom Music");
        menuItem.addActionListener(e -> {
            String url = JOptionPane.showInputDialog("Enter file path or YouTube link:");
            if (url != null && !url.isEmpty()) {
                if (url.contains("youtube.com") || url.contains("youtu.be")) {
                    openYouTube(url);
                } else {
                    JOptionPane.showMessageDialog(null, "Custom music only supports YouTube links currently!", "Info", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        return menuItem;
    }

    private JMenuItem createStopMusicMenuItem() {
        JMenuItem menuItem = new JMenuItem("Stop Music");
        menuItem.addActionListener(e -> {
            musicPlayer.stopMusic();
            JOptionPane.showMessageDialog(null, "Music Stopped", "Music Changed", JOptionPane.INFORMATION_MESSAGE);
        });
        return menuItem;
    }

    private void openYouTube(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (IOException | URISyntaxException ex) {
            JOptionPane.showMessageDialog(null, "Failed to open YouTube: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    
}
