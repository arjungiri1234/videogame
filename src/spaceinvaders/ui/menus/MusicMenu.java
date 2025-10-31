package spaceinvaders.ui.menus;

import javax.sound.sampled.*;
import javax.swing.*;
import java.io.File;
import java.net.URL;

public class MusicMenu extends JMenu {

    private Clip clip;

    public MusicMenu() {
        super("Music");

        addMusicItem("Music 1", "./src/spaceinvaders/resources/Music1.wav");
        addMusicItem("Music 2", "./src/spaceinvaders/resources/Music2.wav");
        addMusicItem("Music 3", "./src/spaceinvaders/resources/Music3.wav");

        addSeparator();

        JMenuItem customItem = new JMenuItem("Custom Music (URL or File)");
        customItem.addActionListener(e -> {
            String path = JOptionPane.showInputDialog("Enter music file path or URL:");
            if (path != null && !path.isEmpty()) {
                playMusic(path);
            }
        });
        add(customItem);

        JMenuItem stopItem = new JMenuItem("Stop Music");
        stopItem.addActionListener(e -> stopMusic());
        add(stopItem);
    }

    private void addMusicItem(String label, String path) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(e -> playMusic(path));
        add(item);
    }

    private void playMusic(String path) {
        stopMusic();
        try {
            AudioInputStream audioStream;

            if (path.startsWith("http")) {
                audioStream = AudioSystem.getAudioInputStream(new URL(path));
            } else {
                audioStream = AudioSystem.getAudioInputStream(new File(path));
            }

            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // loop forever
            clip.start();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Failed to play music:\n" + e.getMessage(),
                "Music Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void stopMusic() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
        }
    }
}

