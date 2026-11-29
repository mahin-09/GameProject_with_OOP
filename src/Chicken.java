<<<<<<< HEAD
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Image;
=======
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
>>>>>>> 2f342e6618aaf1abd8cb8b958342a56cf4ae2f03

public class Chicken {

    private Image image;

    private int x = 100;
    private int y = 70;

    private int width = 120;
    private int height = 80;

    public Chicken() {

        ImageIcon icon = new ImageIcon("src/chicken.png");

        image = icon.getImage();
    }

    public void draw(Graphics g) {

        g.drawImage(image, x, y, width, height, null);
    }
}