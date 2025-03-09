package spaceinvaders;

import javax.sound.sampled.*;
import javax.swing.*;
import java.io.IOException;
import java.io.InputStream;

public class MusicPlayer {
    private Clip clip;

    public void playMusic(InputStream musicStream) {
        stopMusic(); //
        
        try {
            if (musicStream == null) {
                JOptionPane.showMessageDialog(null, "Error: Music file not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicStream);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);

            clip.start();

            JOptionPane.showMessageDialog(null, "Now Playing", "Music Changed", JOptionPane.INFORMATION_MESSAGE);

        } catch (UnsupportedAudioFileException e) {
            JOptionPane.showMessageDialog(null, "Error: Unsupported audio format!\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error: Failed to read audio file!\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (LineUnavailableException e) {
            JOptionPane.showMessageDialog(null, "Error: Audio line unavailable!\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
    }




}
