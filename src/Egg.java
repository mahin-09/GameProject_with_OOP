import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public class Egg {

    private int x;
    private int y;

    private int width = 24;
    private int height = 30;

    private int speed = 4;

    private Image image;

    public Egg(int x, int y) {

        this.x = x;
        this.y = y;

        // Try to load egg.png from the project resources
        URL imageURL = getClass().getResource("/egg.png");

        if (imageURL == null) {
            imageURL = getClass().getResource("egg.png");
        }

        // Load the image only if it was found
        if (imageURL != null) {

            ImageIcon icon = new ImageIcon(imageURL);
            image = icon.getImage();
        }
    }

    public void move() {

        y = y + speed;
    }

    public void draw(Graphics g) {

        if (image != null) {

            g.drawImage(image, x, y, width, height, null);

        } else {

            // Fallback drawing if egg.png cannot be found
            g.setColor(java.awt.Color.WHITE);
            g.fillOval(x, y, width, height);

            g.setColor(java.awt.Color.BLACK);
            g.drawOval(x, y, width, height);
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}