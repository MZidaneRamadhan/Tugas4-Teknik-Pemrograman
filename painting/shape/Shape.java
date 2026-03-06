package painting.shape;

public abstract class Shape {
    private String shape_name;

    public Shape(String shape_name) {
        this.shape_name = shape_name;
    }

    // -----------------------------------------
    // Subclasses must provide an implementation
    // that computes the area for the shape.
    // -----------------------------------------
    public abstract double area();

    // -----------------------------------
    // Returns the shape as a String.
    // -----------------------------------
    public String toString() {
        return " of radius " + shape_name;
    }
}
