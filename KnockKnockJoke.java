import javax.swing.JFrame;
import java.awt.Graphics;

public class KnockKnockJoke extends JFrame {

    public KnockKnockJoke() {
        setTitle("Knock-Knock Joke");
        setSize(500, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // Display knock-knock joke in top-left corner
        g.drawString("Knock knock.", 20, 50);
        g.drawString("Who's there?", 20, 70);
        g.drawString("Lettuce.", 20, 90);
        g.drawString("Lettuce who?", 20, 110);
        g.drawString("Lettuce in, it's cold out here!", 20, 130);
    }

    public static void main(String[] args) {
        KnockKnockJoke window = new KnockKnockJoke();
        window.setVisible(true);
    }
}