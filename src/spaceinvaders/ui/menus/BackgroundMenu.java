package spaceinvaders.ui.menus;

import javax.swing.*;
import spaceinvaders.SpaceInvadersUI;
import spaceinvaders.ui.animation.*;

public class BackgroundMenu extends JMenu {

    public BackgroundMenu(SpaceInvadersUI game) {
        super("Background");

        JMenuItem none = new JMenuItem("None");
        JMenuItem stars = new JMenuItem("Stars");
        JMenuItem matrix = new JMenuItem("Matrix");

        add(none);
        add(stars);
        add(matrix);

        // Turn OFF animation
        none.addActionListener(e -> game.setBackgroundAnimation(null));

        // Stars ON — use UI-based overload constructor
        stars.addActionListener(e ->
            game.setBackgroundAnimation(new StarsBackground(game))
        );

        // Matrix ON — use UI-based overload constructor
        matrix.addActionListener(e ->
            game.setBackgroundAnimation(new MatrixBackground(game))
        );
    }
}
