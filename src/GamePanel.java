
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class GamePanel extends JPanel {

    private Image background;
    private Chicken chicken;

    private ArrayList<Egg> eggs = new ArrayList<>();

    private Timer gameTimer;

    private int eggCounter = 0;

    public GamePanel() {

        setPreferredSize(new Dimension(900, 600));

        background = new ImageIcon(
                getClass().getResource("game_BG.jpeg")
        ).getImage();

        chicken = new Chicken();

        gameTimer = new Timer(16, e -> {

            chicken.move();

            eggCounter++;

            if (eggCounter >= 90) {

                eggs.add(new Egg(
                        chicken.getEggX(),
                        chicken.getEggY()
                ));

                eggCounter = 0;
            }

            Iterator<Egg> iterator = eggs.iterator();

            while (iterator.hasNext()) {

                Egg egg = iterator.next();

                egg.move();

                if (egg.getY() > getHeight()) {

                    iterator.remove();
                }
            }

            repaint();
        });

        gameTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Draw background picture
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);

        // Draw chicken running line
        g.setColor(Color.BLACK);
        g.drawLine(50, 150, 850, 150);

        // Draw chicken
        chicken.draw(g);

        // Draw all eggs
        for (Egg egg : eggs) {

            egg.draw(g);
        }

        // Draw title
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Chicken Egg Catcher", 320, 50);
    }
}
