import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class Rainfall extends JPanel {

    class Raindrop {
        int x;
        int y;
        int speed;
        int length;

        Raindrop() {
            reset();
        }

        void reset() {
            x = random.nextInt(Math.max(getWidth(), 800));
            y = -random.nextInt(600);

            // Fast rain
            speed = 5 + random.nextInt(18);

            // Different drop lengths
            length = 10 + random.nextInt(20);
        }

        void fall() {
            y += speed;

            // When drop reaches bottom, create it again at top
            if (y > getHeight()) {
                reset();
            }
        }
    }

    Random random = new Random();

    ArrayList<Raindrop> drops = new ArrayList<>();

    public Rainfall() {

        // Heavy rainfall
        for (int i = 0; i < 250; i++) {
            drops.add(new Raindrop());
        }

        // ~60 FPS
        Timer timer = new Timer(16, e -> {

            for (Raindrop drop : drops) {
                drop.fall();
            }

            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Dark background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw rain
        g.setColor(new Color(100, 180, 255));

        for (Raindrop drop : drops) {

            g.drawLine(
                    drop.x,
                    drop.y,
                    drop.x,
                    drop.y + drop.length
            );
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("reinfaaalll");

        Rainfall rainfall = new Rainfall();

        frame.add(rainfall);

        frame.setSize(800, 600);

        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}
