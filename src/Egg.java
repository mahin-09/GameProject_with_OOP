
import java.awt.Color;
import java.awt.Graphics;

public class Egg {

    private int x;
    private int y;

    private int width = 16;
    private int height = 22;

    private int speed = 4;

    public Egg(int x, int y) {

        this.x = x;
        this.y = y;
    }

    public void move() {

        y = y + speed;
    }

    public void draw(Graphics g) {

        g.setColor(Color.WHITE);
        g.fillOval(x, y, width, height);

        g.setColor(Color.BLACK);
        g.drawOval(x, y, width, height);
    }

    public int getY() {

        return y;
    }
}
