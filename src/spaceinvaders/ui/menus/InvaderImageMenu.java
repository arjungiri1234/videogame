package spaceinvaders.ui.menus;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.SpaceInvadersUI;

public class InvaderImageMenu extends JMenu {

    private final SpaceInvadersUI game;

    public InvaderImageMenu(SpaceInvadersUI game) {
        super("Invader Image");
        this.game = game;

        // Predefined invader images
        addMenuItem("Invader Original", "./src/spaceinvaders/resources/InvaderImage.png");
        addMenuItem("Invader 1", "./src/spaceinvaders/resources/Invader1.png");
        addMenuItem("Invader 2", "./src/spaceinvaders/resources/Invader2.png");
        addMenuItem("Invader 3", "./src/spaceinvaders/resources/Invader3.png");

        addSeparator();

        // Custom image URL or file
        JMenuItem customItem = new JMenuItem("Custom Image (URL or File)");
        customItem.addActionListener(e -> {
            String path = JOptionPane.showInputDialog("Enter invader image file path or URL:");
            if (path != null && !path.isEmpty()) {
                game.imageSelection.setCustomInvaderImage(path);
            }
        });
        add(customItem);
    }

    private void addMenuItem(String label, String path) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.imageSelection.setCustomInvaderImage(path);
            }
        });
        add(item);
    }
}
