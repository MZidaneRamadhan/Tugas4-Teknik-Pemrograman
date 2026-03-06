package painting.shape;

public class Cylinder extends Shape {
    private double radius; // radius in feet
    private double height; // radius in feet
    // ----------------------------------
    // Constructor: Sets up the sphere.
    // ----------------------------------

    public Cylinder(double r, double h) {
        super("Sphere");
        radius = r;
        height = h;
    }

    // -----------------------------------------
    // Returns the surface area of the sphere.
    // -----------------------------------------
    @Override
    public double area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    // -----------------------------------
    // Returns the sphere as a String.
    // -----------------------------------
    public String toString() {
        return super.toString() + " of radius " + radius + " and height " + height;
    }
}
