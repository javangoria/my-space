import javax.swing.*;
import java.awt.*;

public class Basketball extends JPanel {
    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Sky
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 800, 500);
        
        // Sun
        g.setColor(Color.YELLOW);
        g.fillOval(650, 50, 80, 80);
        
        // Sun rays
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 12; i++) {
            int angle = i * 30;
            int x1 = 690 + (int)(45 * Math.cos(Math.toRadians(angle)));
            int y1 = 90 + (int)(45 * Math.sin(Math.toRadians(angle)));
            int x2 = 690 + (int)(65 * Math.cos(Math.toRadians(angle)));
            int y2 = 90 + (int)(65 * Math.sin(Math.toRadians(angle)));
            g.drawLine(x1, y1, x2, y2);
        }
        
        // Clouds
        g.setColor(Color.WHITE);
        // Cloud 1
        g.fillOval(100, 80, 70, 50);
        g.fillOval(140, 70, 80, 60);
        g.fillOval(190, 80, 70, 50);
        // Cloud 2
        g.fillOval(400, 60, 60, 40);
        g.fillOval(440, 50, 70, 50);
        g.fillOval(490, 60, 60, 40);
        
        // Grass
        g.setColor(new Color(34, 139, 34));
        g.fillRect(0, 380, 800, 120);
        
        // Basketball court
        g.setColor(new Color(255, 165, 0));
        g.fillRect(150, 300, 500, 80);  

        // Court lines
        g.setColor(Color.WHITE);
        g.drawLine(400, 300, 400, 380); // Half line
        g.drawLine(150, 340, 650, 340); // Free throw line
        g.drawArc(350, 300, 100, 80, 0, 180); // Three-point line arc
        g.drawLine(150, 300, 150, 380); // Left sideline
        g.drawLine(650, 300, 650, 380); // Right sideline
        g.drawLine(150, 300, 650, 300); // Baseline
        g.drawLine(150, 380, 650, 380); // Baseline

        // Basketball hoop
        g.setColor(Color.RED);
        g.fillRect(375, 200, 50, 50); // Backboard
        g.setColor(Color.ORANGE);
        g.fillOval(385, 220, 30, 30); // Rim
        g.setColor(Color.RED);
        g.fillRect(385, 250, 30, 50); // Net

        // Basketball
        g.setColor(new Color(255, 140, 0));         
        g.fillOval(200, 350, 30, 30); // Ball
        g.setColor(Color.BLACK);
        g.drawLine(215, 350, 215, 380); // Ball line
        g.drawLine(200, 365, 230, 365); // Ball line


        }
        
    
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Basketball Court");
        Basketball panel = new Basketball();
        frame.add(panel);
        frame.setSize(800, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
