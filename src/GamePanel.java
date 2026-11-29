
import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private Image background;
    private Chicken chicken;

    public GamePanel() {

        setPreferredSize(new Dimension(900, 600));

        background = new ImageIcon(
                getClass().getResource("game_BG.jpeg")
        ).getImage();

        chicken = new Chicken();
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

        // Draw title
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Chicken Egg Catcher", 320, 50);
    }
}
