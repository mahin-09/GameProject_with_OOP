
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.*;

public class GamePanel extends JPanel {

    private Image background;

    private Chicken chicken;
    private Basket basket;

    private ArrayList<Egg> eggs = new ArrayList<>();

    private Timer gameTimer;

    private int eggCounter = 0;

    private int score = 0;

    // Lives system
    private int lives = 3;
    private boolean gameOver = false;

    public GamePanel() {

        setPreferredSize(new Dimension(900, 600));

        // Load background image
        background = new ImageIcon(
                getClass().getResource("game_BG.jpeg")
        ).getImage();

        // Create chicken and basket
        chicken = new Chicken();
        basket = new Basket();

        // LEFT arrow key
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke("LEFT"),
                "moveLeft"
        );

        getActionMap().put("moveLeft", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if (!gameOver) {

                    basket.moveLeft();

                    repaint();
                }
            }
        });

        // RIGHT arrow key
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke("RIGHT"),
                "moveRight"
        );

        getActionMap().put("moveRight", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if (!gameOver) {

                    basket.moveRight(getWidth());

                    repaint();
                }
            }
        });

        // Game timer
        gameTimer = new Timer(16, e -> {

            if (gameOver) {
                return;
            }

            chicken.move();

            // Generate eggs
            eggCounter++;

            if (eggCounter >= 90) {

                Egg newEgg = new Egg(
                        chicken.getEggX(),
                        chicken.getEggY()
                );

                eggs.add(newEgg);

                eggCounter = 0;
            }

            // Move eggs and check collision
            Iterator<Egg> iterator = eggs.iterator();

            while (iterator.hasNext()) {

                Egg egg = iterator.next();

                egg.move();

                // Check collision between egg and basket
                boolean caught =
                        egg.getX() < basket.getX() + basket.getWidth()
                        &&
                        egg.getX() + egg.getWidth() > basket.getX()
                        &&
                        egg.getY() + egg.getHeight() >= basket.getY()
                        &&
                        egg.getY() <= basket.getY() + basket.getHeight();

                if (caught) {

                    score++;

                    iterator.remove();
                }

                // Remove missed eggs
                else if (egg.getY() > getHeight()) {

                    lives--;

                    iterator.remove();

                    // Game Over
                    if (lives <= 0) {

                        lives = 0;
                        gameOver = true;

                        gameTimer.stop();
                    }
                }
            }

            repaint();
        });

        gameTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Draw background
        g.drawImage(
                background,
                0,
                0,
                getWidth(),
                getHeight(),
                this
        );

        // Draw chicken running line
        g.setColor(Color.BLACK);
        g.drawLine(50, 150, 850, 150);

        // Draw chicken
        chicken.draw(g);

        // Draw falling eggs
        for (Egg egg : eggs) {

            egg.draw(g);
        }

        // Draw basket
        basket.draw(g);

        // Draw score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 30, 45);

        // Draw lives as hearts
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 35));

        for (int i = 0; i < lives; i++) {

            g.drawString("\u2665", 740 + (i * 40), 50);
        }

        // Draw title
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Chicken Egg Catcher", 320, 50);

        // Game Over screen
        if (gameOver) {

            // Dark overlay
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, getWidth(), getHeight());

            // Game Over text
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            g.drawString("GAME OVER", 250, 280);

            // Final score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Final Score: " + score, 330, 340);
        }
    }
}
