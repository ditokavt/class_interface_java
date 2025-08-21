public class Circle implements Shape {
    private int lenght;
    final double Pi = 3.14159;

    @Override
    public double CalculateArea() {
        return lenght*Pi;
    }

    public Circle(int lenght) {
        this.lenght = lenght;
    }

    public Circle() {
    }
}
