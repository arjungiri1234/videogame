package spaceinvaders.ui.animation;

import java.awt.*;
import java.util.Random;

public class MatrixBackground implements BackgroundAnimation {

    private final Random rand = new Random();
    private final int[] yPositions = new int[120];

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

