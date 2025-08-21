public class Cone implements Shape{
    private int radius;
    private int height;
    private int conus;
    final double Pi = 3.14159;

    public Cone(int radius, int height, int conus) {
        this.radius = radius;
        this.height = height;
        this.conus = conus;
    }

    public Cone() {
    }

    @Override
    public double CalculateArea() {
        return (Pi*radius*(radius+ Math.sqrt(Math.pow(height, 2)+ Math.pow(radius, 2))));
    }
}
