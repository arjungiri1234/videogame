package spaceinvaders;

import javax.swing.*;

import spaceinvaders.ui.menus.GameMenuBar; //adding a import


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Space Invaders with Images");
            SpaceInvadersUI game = new SpaceInvadersUI();
            frame.add(game);
            frame.setJMenuBar(new GameMenuBar(frame, game));//adding a menubar 
            frame.setSize(600, 700);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
            frame.setVisible(true);
        });
    }
}
