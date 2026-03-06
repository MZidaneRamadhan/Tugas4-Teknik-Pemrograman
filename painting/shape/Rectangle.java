package painting.shape;

public class Rectangle extends Shape {
    private double lenght; // radius in feet
    private double width; // radius in feet
    // ----------------------------------
    // Constructor: Sets up the sphere.
    // ----------------------------------

    public Rectangle(double l, double w) {
        super("Sphere");
        lenght = l;
        width = w;
    }

    // -----------------------------------------
    // Returns the surface area of the sphere.
    // -----------------------------------------
    @Override
    public double area() {
        return lenght * width;
    }

    // -----------------------------------
    // Returns the sphere as a String.
    // -----------------------------------
    public String toString() {
        return super.toString() + " of radius " + lenght * width;
    }
}
