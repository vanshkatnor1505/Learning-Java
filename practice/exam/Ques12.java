package practice.exam;
import java.applet.Applet;
import java.awt.Graphics;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;

// ! eh chlna henio AI naal kita

public class Ques12 extends Applet implements MouseListener{
    String msg = "Click anywhere in the Applet";

    // Initialize Applet
    public void init() {
        addMouseListener(this);
    }

    // Display message
    public void paint(Graphics g) {
        g.drawString(msg, 50, 100);
    }

    // Mouse clicked event
    public void mouseClicked(MouseEvent e) {
        msg = "Mouse Clicked!";
        repaint();
    }

    public void mousePressed(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }
}
