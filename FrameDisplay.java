
import GeometricObjects.Polygon;
import java.awt.Color;
import javax.swing.*;

/**
 * Defines a frame to which a panel with drawings will be added.
 * 
 * @author Prof. Antonio Hernandez
 */
public class FrameDisplay extends JFrame
{
    int WIDTH = 500;
    int HEIGHT = 500;
    
    private GraphDisplay panel;

    public FrameDisplay(Polygon pol)
    {
        this(pol, new Polygon[0]);
    }

    public FrameDisplay(Polygon pol, Polygon[] monsters)
    {
        setTitle("Project 3");
        setSize(WIDTH, HEIGHT);
        setResizable(false);

        panel = new GraphDisplay(WIDTH, HEIGHT, pol, monsters);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEtchedBorder());
        
        add(panel);
        
        pack(); //sizes the frame so that the panel is at, or above,
                //the preferred size
    }

}
