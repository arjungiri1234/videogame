package spaceinvaders.ui.animation;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class StarsBackground implements BackgroundAnimation {

    private final ArrayList<Point> stars = new ArrayList<>();
    private final Random rand = new Random();

    public StarsBackground() {
        for (int i = 0; i < 100; i++) {
            stars.add(new Point(rand.nextInt(800), rand.nextInt(700)));
        }
    }

    @Override
    public void update() {
        for (Point star : stars) {
            star.y += 2;
            if (star.y > 700) star.y = 0;
        }
    }

    @Override
    public void draw(Graphics g, int width, int height) {
        g.setColor(Color.WHITE);
        for (Point star : stars) {
            g.fillRect(star.x, star.y, 2, 2);
        }
    }
}

