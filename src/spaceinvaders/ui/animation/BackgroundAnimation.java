package spaceinvaders.ui.animation;

import java.awt.Graphics;

public interface BackgroundAnimation {
    void update();
    void draw(Graphics g, int width, int height);
}
