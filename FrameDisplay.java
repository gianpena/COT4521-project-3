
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
        setTitle("Project 3 - utilities");
        setSize(WIDTH, HEIGHT);

        panel = new GraphDisplay(WIDTH, HEIGHT, pol);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEtchedBorder());
        
        add(panel);
        
        pack(); //sizes the frame so that the panel is at, or above,
                //the preferred size
    }

}
