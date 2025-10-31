package spaceinvaders;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;


import spaceinvaders.ui.animation.BackgroundAnimation;   // NEW
import spaceinvaders.ui.animation.StarsBackground;        // NEW (default animation)
import spaceinvaders.ui.animation.MatrixBackground;    // used if selected in menu later

public class SpaceInvadersUI extends JPanel implements ActionListener, KeyListener {

    private final Timer timer;
    public ArrayList<InvaderBox> invaderboxes;
    public ArrayList<Bullet> bullets;
    public Random random;
    public boolean moveLeft, moveRight;
    private final ListenerActions listenerActions;
    public final ImageSelection imageSelection;
    private final PaintingActions paintingActions;
    private int shooter_width = 50;
    private int shooter_height = 60;
    private int shooter_X_Coordinate = 200;
    public static int breakpointcounter = 0;

    
    private boolean shooting = false; // Tracks if space is held
    private Timer fireTimer; // Fires bullets repeatedly

        // Adding Background animation reference
    private BackgroundAnimation backgroundAnimation;

    // Adding Setter so menus can change animation
    public void setBackgroundAnimation(BackgroundAnimation animation) {
        this.backgroundAnimation = animation;
    }

    // Constructor
    public SpaceInvadersUI() {
        //
        timer = new Timer(20, this); // 20ms delay for smoother animations
        invaderboxes = new ArrayList<>(); // Need to describe what ArrayList<> is.
        bullets = new ArrayList<>();
        random = new Random();
        moveLeft = false;
        moveRight = false;
        listenerActions = new ListenerActions();
        imageSelection = new ImageSelection();
        paintingActions = new PaintingActions();
        // For debugging

        // Set images
        imageSelection.setGameImages();

        setFocusable(true);
        addKeyListener(this);
        timer.start();

        fireTimer = new Timer(200, e -> {
            if (shooting) {
                int shooter_X = getShooter_X_Coordinate();
                int width = getShooterWidth();
                int height = getShooterHeight();

                bullets.add(new Bullet(shooter_X + width / 2, getHeight() - height));
            }
        });
        fireTimer.start();  // Start bullet firing system
    }

    @Override
    // Perhaps change this to specifically look for timer event or move all code to
    // ListenerActions and add overloading
    public void actionPerformed(ActionEvent e) {
        listenerActions.updatePositions(this);

        // Update background animation every frame
        if (backgroundAnimation != null) {
            backgroundAnimation.update();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        listenerActions.keyPressed(e, this);
        
    // Start shooting when SPACE is held
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
        shooting = true;
    }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        listenerActions.keyReleased(e, this);
        // Stop shooting when SPACE is released
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            shooting = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used. Not providing an implementation Violates Interface Segregation
        // Principle
        // Could be used for character keys.
     
    }

    @Override
    // Let's move these methods into a separate PaintUI class
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw animated background first
        if (backgroundAnimation != null) {
            backgroundAnimation.draw(g, getWidth(), getHeight());
        }
        else{
             setBackground(Color.BLACK);
        }
       

        // Draw shooter (rectangle)
        paintingActions.drawShooter(g, this);

        // Draw falling invaderboxes (as images)
        paintingActions.drawInvaders(g, invaderboxes, imageSelection.getInvaderImage(), this);

        // Draw bullets (bullets)
        paintingActions.drawBullets(g, bullets, this); //Added "this" to support bullet image feature
    }

    public int getShooterWidth() {
        return (shooter_width);
    }

    public int getShooterHeight() {
        return (shooter_height);
    }

    public int getShooter_X_Coordinate() {
        return (shooter_X_Coordinate);
    }

    public void setShooter_X_Coordinate(int shooter_X) {
        shooter_X_Coordinate = shooter_X;
    }

    // These are the characters or objects used in the game. Create a shooter class
    // thing.

    // Inner class representing falling invaderboxes
    public class InvaderBox {
        int x, y, size;

        public InvaderBox(int x, int y, int size) {
            this.x = x;
            this.y = y;
            this.size = size;
        }
    }

    // Inner class representing bullets (bullets)
    // Look for Java bullet class
    public class Bullet {
        int x, y;

        public Bullet(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
