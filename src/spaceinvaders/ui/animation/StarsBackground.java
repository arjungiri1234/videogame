package spaceinvaders.ui.animation;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class StarsBackground implements BackgroundAnimation {


    private final int width;
    private final int height;
    private final ArrayList<Point> stars = new ArrayList<>();
    private final Random rand = new Random();

    public StarsBackground(int width, int height) {
        this.width = width;
        this.height = height;
        for (int i = 0; i < 100; i++) {
            stars.add(new Point(rand.nextInt(800), rand.nextInt(700)));
        }
    }

    // Overload constructor for UI compatibility: new StarsBackground(game)
    public StarsBackground(spaceinvaders.SpaceInvadersUI game) {
        this(game.getWidth(), game.getHeight());
    }

    @Override
    public void update() {
        for (Point star : stars) {
            star.y += 2;
            //Reset stars to top when it reaches bottom
            if (star.y > height) {
                star.y = 0;
                star.x = rand.nextInt(width); // random new X
            }
        }
    }

    @Override
    public void draw(Graphics g, int width, int height) {
       //  fill background black
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, width, height);

        // drawing  stars
        g.setColor(Color.WHITE);
        for (Point star : stars) {
            g.fillRect(star.x, star.y, 2, 2);
        }
    }
}

