package spaceinvaders.ui.menus;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.SpaceInvadersUI;
import spaceinvaders.ImageSelection;

public class ShooterImageMenu extends JMenu {

    private final SpaceInvadersUI game;

    public ShooterImageMenu(SpaceInvadersUI game) {
        super("Shooter Image");
        this.game = game;

        // Predefined shooter images
        addMenuItem("Shooter Original", "./src/spaceinvaders/resources/ShooterImage.png");
        addMenuItem("Shooter 1", "./src/spaceinvaders/resources/Shooter1.png");
        addMenuItem("Shooter 2", "./src/spaceinvaders/resources/Shooter2.png");

        addSeparator();

        // Custom image URL or file
        JMenuItem customItem = new JMenuItem("Custom Image (URL or File)");
        customItem.addActionListener(e -> {
            String path = JOptionPane.showInputDialog("Enter image file path or URL:");
            if (path != null && !path.isEmpty()) {
                game.imageSelection.setCustomShooterImage(path);
            }
        });
        add(customItem);
    }

    private void addMenuItem(String label, String path) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.imageSelection.setCustomShooterImage(path);
            }
        });
        add(item);
    }
}
