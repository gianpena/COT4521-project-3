import GeometricObjects.Polygon;
import GeometricObjects.Vector;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Defines the panel the drawings will be made in.
 * 
 * @author Prof. Antonio Hernandez
 */
public class GraphDisplay extends JPanel implements KeyListener
{
    Polygon pol; //geometric objects

    /**
     * Parameterized constructor.
     */
    public GraphDisplay(int width, int height, Polygon pol)
    {
        this.pol = pol;
        setBackground(Color.white);
        Dimension d = new Dimension(width, height);
        setPreferredSize(d);
        setFocusable(true); //for this panel to have the keyboard focus;
                            //required for arrow keys to work
        
        addKeyListener(this); //register this panel with key events
    }

    /**
     * Polygon is translated according to arrow key pressed.
     */
    @Override
    public void keyPressed(KeyEvent e)
    {        
        Vector v;
        switch(e.getKeyCode())
        {
            case KeyEvent.VK_LEFT:
                            v = new Vector(-2, 0);
                            pol.translate(v);
                            break;
            case KeyEvent.VK_RIGHT:
                            v = new Vector(2, 0);
                            pol.translate(v);
                            break;
            case KeyEvent.VK_UP:
                            v = new Vector(0, -2);
                            pol.translate(v);
                            break;
            case KeyEvent.VK_DOWN:
                            v = new Vector(0, 2);
                            pol.translate(v);
                            break;
        }
        
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e){}

    @Override
    public void keyTyped(KeyEvent e){}

    /**
     * Paints this panel; the system invokes it every time
     * it deems necessary to redraw the panel.
     */
    @Override
    public void paint(Graphics g)
    {
        super.paint(g); //clears window
        
        pol.draw(g);
    }
}
