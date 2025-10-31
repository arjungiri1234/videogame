package spaceinvaders.ui.menus;

import javax.swing.*;
import spaceinvaders.SpaceInvadersUI;

public class GameMenuBar extends JMenuBar {

    public GameMenuBar(JFrame frame, SpaceInvadersUI game) {

        // Shooter Image Menu
        ShooterImageMenu shooterMenu = new ShooterImageMenu(game);
        add(shooterMenu);

        // Invader Image Menu
        InvaderImageMenu invaderMenu = new InvaderImageMenu(game);
        add(invaderMenu);

        // Bullet Type Menu
        BulletMenu bulletMenu = new BulletMenu(game);
        add(bulletMenu);

        // Music Menu
        MusicMenu musicMenu = new MusicMenu();
        add(musicMenu);

        BackgroundMenu bgMenu = new BackgroundMenu(game);
        add(bgMenu);

    }
}
