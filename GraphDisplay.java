import GeometricObjects.Polygon;
import GeometricObjects.Vector;
import GeometricObjects.Point;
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
    Polygon goal;
    Polygon[] monsters;

    /**
     * Parameterized constructor.
     */
    public GraphDisplay(int width, int height, Polygon pol)
    {
        this(width, height, pol, new Polygon[0]);
    }

    /**
     * Parameterized constructor with monsters.
     */
    public GraphDisplay(int width, int height, Polygon pol, Polygon[] monsters)
    {
        this.pol = pol;
        this.goal = new Polygon(new Point[]{
            new Point(470,470),
            new Point(470,490),
            new Point(490,490),
            new Point(490,470)
        });
        goal.setInteriorColor(Color.YELLOW);
        this.monsters = monsters;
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
    
    private boolean isInBoundary(Polygon pol) {
        double sx = pol.smallestX();
        double gx = pol.greatestX();
        double sy = pol.smallestY();
        double gy = pol.greatestY();

        return 0 <= sx && sx < getWidth()
            && 0 <= gx && gx < getWidth()
            && 0 <= sy && sy < getHeight()
            && 0 <= gy && gy < getHeight();
    }

    @Override
    public void keyPressed(KeyEvent e)
    {        
        Vector v;
        switch(e.getKeyCode())
        {
            case KeyEvent.VK_LEFT:
                v = new Vector(-5, 0);
                pol.translate(v);

                if(!isInBoundary(pol))
                    pol.translate(v.neg());
                break;
            case KeyEvent.VK_RIGHT:
                v = new Vector(5, 0);
                pol.translate(v);

                if(!isInBoundary(pol))
                    pol.translate(v.neg());
                break;
            case KeyEvent.VK_UP:
                v = new Vector(0, -5);
                pol.translate(v);

                if(!isInBoundary(pol))
                    pol.translate(v.neg());
                break;
            case KeyEvent.VK_DOWN:
                v = new Vector(0, 5);
                pol.translate(v);

                if(!isInBoundary(pol))
                    pol.translate(v.neg());
                break;
        }
        
        repaint();

        if(pol.intersect(goal)) {
            System.exit(0);
        }

        if (monsters != null) {
            for (Polygon monster : monsters) {
                if (monster != null && pol.intersect(monster)) {
                    System.exit(0);
                }
            }
        }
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
        
        if (goal != null) {
            goal.draw(g);
        }

        if (pol != null) {
            pol.draw(g);
        }

        if (monsters != null) {
            for (Polygon monster : monsters) {
                if (monster != null) {
                    monster.draw(g);
                }
            }
        }
    }
}
