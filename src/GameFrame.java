
import java.security.Key;

import javax.swing.*;

public class GameFrame extends JFrame {

    // Constructor
    public GameFrame() {

        GamePanel panel = new GamePanel();

        setTitle("Chicken Egg Catcher");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(panel);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    
    public static void main(String[] args) {

        GameFrame frame = new GameFrame();
    }
}

  