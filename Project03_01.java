
import GeometricObjects.Point;
import GeometricObjects.Polygon;
import java.awt.Color;
import javax.swing.*;

/**
 * Illustrates using arrows keys.
 */
public class Project03_01
{
    public static void main(String[] args)
    {
        new Project03_01();
    }
    
    public Project03_01()
    {
        //defines polygon with 4 vertices
        Point[] pointList = new Point[4];
        pointList[0] = new Point(100, 100);
        pointList[1] = new Point(120, 80);
        pointList[2] = new Point(140, 100);
        pointList[3] = new Point(120, 120);
        
        Polygon pol = new Polygon(pointList);
        pol.setInteriorColor(Color.CYAN);
                                
        //graphing
        FrameDisplay frame = new FrameDisplay(pol);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
    }
}
