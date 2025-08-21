public class Cylinder implements Shape {
    private int radius;
    private int height;
    final double Pi = 3.14159;
    @Override
    public double CalculateArea() {
        return (2*Pi*radius*height)+(2*Pi*(Math.pow(radius, 2)));
    }

    public Cylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public Cylinder() {
    }
}
