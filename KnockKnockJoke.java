import javax.swing.JFrame;
import javax.awt.Graphics;


public class KnockKnockJoke extends JFrame {

    public KnockKnockJoke() {
        setTitle("Knock Knock Joke");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

     @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawString("Knock Knock", 50, 50);
        g.drawString("Who's there?", 50, 70);
        g.drawString("Boo", 50, 90);
        g.drawString("Boo who?", 50, 110);
        g.drawString("Don't cry, it's just a joke!", 50, 130);
    }   
    public static void main(String[] args) {
        JFrame frame = new JFrame("Knock Knock Joke");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}