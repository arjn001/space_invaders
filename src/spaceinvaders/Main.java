package spaceinvaders;

import javax.swing.*;

import spaceinvaders.menu_bar.GameMenuBar;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Space Invaders with Images");


            //  Created MusicPlayer instance
            MusicPlayer musicPlayer = new MusicPlayer();


            // declaring game
            SpaceInvadersUI game = new SpaceInvadersUI(frame);

            //  Integrated GameMenuBar
            GameMenuBar menuBar = new GameMenuBar(game.imageSelection, game, musicPlayer);
            frame.setJMenuBar(menuBar);
            frame.add(game);
            frame.setSize(600, 700);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

//we are here
