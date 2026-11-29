import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class Basket {

    private int x = 395;
    private int y = 520;

    private int width = 110;
    private int height = 38;

    private int speed = 10;

    public Basket() {

    }

    public void moveLeft() {

        x = x - speed;

        if (x < 0) {
            x = 0;
        }
    }

    public void moveRight(int panelWidth) {

        x = x + speed;

        if (x + width > panelWidth) {
            x = panelWidth - width;
        }
    }

    public void draw(Graphics g) {

        // Main dark red basket body
        g.setColor(new Color(80, 20, 18));
        g.fillRoundRect(x, y, width, height, 12, 12);

        // Faded red surface
        g.setColor(new Color(145, 48, 38));
        g.fillRoundRect(x + 4, y + 5, width - 8, height - 10, 8, 8);

        // Dark border
        g.setColor(new Color(45, 15, 12));
        g.drawRoundRect(x, y, width, height, 12, 12);

        // Top rim
        g.setColor(new Color(65, 25, 20));
        g.fillRect(x - 3, y, width + 6, 5);

        // Dirty patches
        g.setColor(new Color(85, 55, 35));
        g.fillRect(x + 12, y + 10, 9, 4);
        g.fillRect(x + 78, y + 24, 13, 4);
        g.fillRect(x + 45, y + 7, 7, 3);

        // Scratches
        g.setColor(new Color(55, 25, 20));
        g.drawLine(x + 8, y + 8, x + 18, y + 13);
        g.drawLine(x + 92, y + 9, x + 100, y + 15);
        g.drawLine(x + 28, y + 29, x + 38, y + 25);
        g.drawLine(x + 70, y + 15, x + 82, y + 19);

        // Vertical strips
        g.setColor(new Color(75, 30, 25));
        g.drawLine(x + 20, y + 7, x + 20, y + height - 5);
        g.drawLine(x + 88, y + 7, x + 88, y + height - 5);

        // Watermark background plaque
        g.setColor(new Color(45, 20, 15));
        g.fillRoundRect(x + 24, y + 7, 62, 27, 8, 8);

        // Plaque golden border
        g.setColor(new Color(218, 165, 70));
        g.drawRoundRect(x + 24, y + 7, 62, 27, 8, 8);

        // IICT text shadow
        g.setFont(new Font("Serif", Font.BOLD, 16));
        g.setColor(Color.BLACK);
        g.drawString("IICT", x + 40, y + 23);

        // Main golden IICT text
        g.setColor(new Color(255, 215, 120));
        g.drawString("IICT", x + 39, y + 22);

        // BASKET text
        g.setFont(new Font("Serif", Font.BOLD, 8));
        g.setColor(new Color(255, 235, 190));
        g.drawString("B A S K E T", x + 31, y + 31);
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
