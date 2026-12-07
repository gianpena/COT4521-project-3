package GeometricObjects;

import java.awt.*;

/**
 * This class represents a point given by its x and y coordinates.
 */
public class Point extends GeometricObject
{
    private double x;
    private double y;

    /**
     * Instantiates a Point object with coordinates (0, 0) and parent's
     * default options.
     */
    public Point()
    {
        x = y = 0;
    }

    /**
     * Instantiates a Point object with coordinates (x, y) and parent's
     * default options.
     * 
     * @param x x-coordinate
     * @param y y-coordinate
     */
    public Point(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the x coordinate of this point.
     * 
     * @return x-coordinate
     */
    public double getX()
    {
        return x;
    }

    /**
     * Returns the y coordinate of this point.
     * 
     * @return y-coordinate
     */
    public double getY()
    {
        return y;
    }

    /**
     * Sets the x-coordinate of this point.
     * 
     * @param x x-coordinate
     */
    public void setX(double x)
    {
        this.x = x;
    }

    /**
     * Sets the y-coordinate of this point.
     * 
     * @param y y-coordinate 
     */
    public void setY(double y)
    {
        this.y = y;
    }

    /**
     * Translates this point by the given vector.
     *
     * @param v given vector
     */
    public void translate(Vector v)
    {
        x += v.getX();
        y += v.getY();
    }

    /**
     * Rotates this point about the origin by the given angle.
     *
     * @param angle angle in degrees
     */
    public void rotate(double angle)
    {
        double angleRadians = Math.toRadians(angle);
        double sine = Math.sin(angleRadians);
        double cosine = Math.cos(angleRadians);

        double x1 = x * cosine - y * sine;
        double y1 = x * sine + y * cosine;

        x = x1;
        y = y1;
    }

    /**
     * Computes the Euclidean distance between this point and the given point.
     *
     * @param p given point
     * @return distance
     */
    public double distance(Point p)
    {
        double dx = x - p.x;
        double dy = y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Computes the midpoint of this point and the given point.
     *
     * @param p given point
     * @return midpoint
     */
    public Point midpoint(Point p)
    {
        return new Point((x + p.x) / 2.0, (y + p.y) / 2.0);
    }

    /**
     * Computes the slope of the line connecting this point and the given point.
     *
     * @param p given point
     * @return slope
     */
    public double slope(Point p)
    {
        if (x == p.x)
            throw new IllegalStateException("Vertical line has undefined slope.");
        return (p.y - y) / (p.x - x);
    }

    /**
     * Computes the point c on the given line segment that is closest to this point.
     *
     * @param ls line segment
     * @return closest point on ls
     */
    public Point closestPoint(LineSegment ls)
    {
        double bx = ls.getBegin().getX();
        double by = ls.getBegin().getY();

        //defines vectors v=(ls.b, ls.e) and w=(ls.b, this point)
        double vx = ls.getEnd().getX() - bx;
        double vy = ls.getEnd().getY() - by;
        double wx = this.x - bx;
        double wy = this.y - by;

        Vector v = new Vector(vx, vy);
        Vector w = new Vector(wx, wy);

        //finds projection factor
        double t = v.dotProduct(w) / v.magnitudeSquared();
        //clamps t to the segment boundaries
        t = Math.max(0, Math.min(1, t));

        return new Point(bx + t * vx, by + t * vy);
    }

    /**
     * Computes the point in the given set of line segments that is closest to this point.
     *
     * @param lsArray array of line segments
     * @return closest point in the set of line segments
     */
    public Point closestPoint(LineSegment[] lsArray)
    {
        Point closest = null;
        double minDistance = Double.MAX_VALUE;

        for (LineSegment ls : lsArray)
        {
            Point c = closestPoint(ls);
            double d = distance(c);
            if (d < minDistance)
            {
                minDistance = d;
                closest = c;
            }
        }

        return closest;
    }

    /**
     * Constructs a String description of this point.
     * 
     * @return String containing a description of this point
     */
    @Override
    public String toString()
    {
        return "POINT (" + x + ", " + y + ") " + super.toString();
    }

    public void draw(Graphics g)
    {
        int radius = 5;

        g.setColor(getInteriorColor());
        g.fillOval((int)x - radius, (int)y - radius, 2 * radius, 2 * radius);
        g.setColor(getBoundaryColor());
        g.drawOval((int)x - radius, (int)y - radius, 2 * radius, 2 * radius);
    }
}
