package spaceinvaders.ui.menus;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spaceinvaders.SpaceInvadersUI;

public class BulletMenu extends JMenu {

    private final SpaceInvadersUI game;

    public BulletMenu(SpaceInvadersUI game) {
        super("Bullet Type");
        this.game = game;

        // Predefined bullet images (or shapes later if needed)
        addMenuItem("Bullet 1", "./src/spaceinvaders/resources/Bullet1.png");
        addMenuItem("Bullet 2", "./src/spaceinvaders/resources/Bullet2.png");

        addSeparator();

        // Custom bullet
        JMenuItem customItem = new JMenuItem("Custom Bullet (URL or File)");
        customItem.addActionListener(e -> {
            String path = JOptionPane.showInputDialog("Enter bullet image file path or URL:");
            if (path != null && !path.isEmpty()) {
                game.imageSelection.setCustomBulletImage(path);
            }
        });
        add(customItem);
    }

    private void addMenuItem(String label, String path) {
        JMenuItem item = new JMenuItem(label);
        item.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                game.imageSelection.setCustomBulletImage(path);
            }
        });
        add(item);
    }
}
