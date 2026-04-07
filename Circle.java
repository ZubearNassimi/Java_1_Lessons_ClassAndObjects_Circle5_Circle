package Lessons.ClassAndObjects.Circle5;

public class Circle
{
    private double radius = 1;
    private String color = "yellow";

    public double computeArea()
    {
        return Math.PI * Math.pow(radius,2);
    }
    public double computeDiameter()

    {
        return 2 * radius;
    }
    public double computePerimeter()

    {
        return 2 * Math.PI * radius;
    }
    public String toString() // no allowed to change: public String toString()
    {
        return ("Radius = "+radius+ " color = "+color);
    }
}
