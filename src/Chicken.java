
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;

public class Chicken {

    private Image image;

    private int x = 50;
    private int y = 70;

    private int width = 120;
    private int height = 80;

    private int speed = 3;
    private int direction = 1;

    public Chicken() {

        ImageIcon icon = new ImageIcon("src/chicken.png");

        image = icon.getImage();
    }

    public void move() {

        x = x + speed * direction;

        if (x <= 50) {
            x = 50;
            direction = 1;
        }

        if (x + width >= 850) {
            x = 850 - width;
            direction = -1;
        }
    }

    public void draw(Graphics g) {

        if (direction == 1) {

            g.drawImage(image, x, y, width, height, null);

        } else {

            g.drawImage(image, x + width, y, -width, height, null);
        }
    }

    public int getEggX() {

        return x + (width / 2) - 8;
    }

    public int getEggY() {

        return y + height;
    }
}
