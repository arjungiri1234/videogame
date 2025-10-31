package spaceinvaders.ui.animation;

import java.awt.*;
import java.util.Random;
import spaceinvaders.SpaceInvadersUI;

public class MatrixBackground implements BackgroundAnimation {

    private final Random rand = new Random();
    private final int[] yPositions = new int[120];

    private final int width;
    private final int height;

    //  New main constructor (matches StarsBackground design)
    public MatrixBackground(int width, int height) {
        this.width = width;
        this.height = height;

        for (int i = 0; i < yPositions.length; i++) {
            yPositions[i] = rand.nextInt(height);
        }
    }

    // Overload for BackgroundMenu → new MatrixBackground(game)
    public MatrixBackground(SpaceInvadersUI game) {
        this(game.getWidth(), game.getHeight()); // reusing  above constructor
    }

    @Override
    public void update() {
        for (int i = 0; i < yPositions.length; i++) {
            yPositions[i] += 8;
            if (yPositions[i] > 700) yPositions[i] = 0;
        }
    }

    @Override
    public void draw(Graphics g, int width, int height) {
        g.setColor(Color.GREEN);
        for (int x = 0; x < yPositions.length; x++) {
            g.drawString("0", x * 7, yPositions[x]);
        }
    }
}

