package GeometricObjects;

/**
 * This class represents a position vector.
 */
public class Vector
{
    private double x; //x component of the vector
    private double y; //y component of the vector

    /**
     * Instantiates a Vector object with components (0, 0).
     */
    public Vector()
    {
        x = y = 0;
    }

    /**
     * Instantiates a Vector object with components (x, y).
     *
     * @param x x-component
     * @param y y-component
     */
    public Vector(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    /**
     * Instantiates a vector defined by two points p1 and p2 (in that order).
     *
     * @param p1 initial point
     * @param p2 terminal point
     */
    public Vector(Point p1, Point p2)
    {
        this(p2.getX() - p1.getX(), p2.getY() - p1.getY());
    }

    /**
     * Returns the x-component of this vector.
     *
     * @return x-component
     */
    public double getX()
    {
        return x;
    }

    /**
     * Returns the y-component of this vector.
     *
     * @return y-component
     */
    public double getY()
    {
        return y;
    }

    /**
     * Returns the magnitude of this vector.
     *
     * @return magnitude
     */
    public double magnitude()
    {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    /**
     * Returns the squared magnitude of this vector.
     *
     * @return squared magnitude
     */
    public double magnitudeSquared()
    {
        return x * x + y * y;
    }

    /**
     * Calculates direction of this vector (given as the
     * counterclockwise angle from the positive x axis).
     *
     * @return direction in degrees
     */
    public double direction()
    {
        double angle = Math.toDegrees(Math.atan2(y, x));
        if (angle < 0) angle += 360;

        return angle;
    }

    /**
     * Adds this vector to the given one.
     *
     * @param v given vector
     * @return sum vector
     */
    public Vector add(Vector v)
    {
        return new Vector(this.x + v.x, this.y + v.y);
    }

    /**
     * Subtracts the given vector from this one.
     *
     * @param v given vector
     * @return difference vector
     */
    public Vector subtract(Vector v)
    {
        return new Vector(this.x - v.x, this.y - v.y);
    }

    /**
     * Computes a vector with same magnitude and direction
     * opposite to that of this vector.
     *
     * @return negated vector
     */
    public Vector neg()
    {
        return new Vector(-x, -y);
    }

    /**
     * Returns the dot product of this vector and the given vector.
     *
     * @param v given vector
     * @return dot product
     */
    public double dotProduct(Vector v)
    {
        return this.x * v.x + this.y * v.y;
    }

    /**
     * Returns the cross product of this vector and the given vector.
     *
     * @param v given vector
     * @return cross product
     */
    public double crossProduct(Vector v)
    {
        return this.x * v.y - this.y * v.x;
    }

    /**
     * Constructs a String description of this vector.
     *
     * @return String containing a description of this vector
     */
    public String toString()
    {
        return "VECTOR (" + x + ", " + y + ")";
    }
}
