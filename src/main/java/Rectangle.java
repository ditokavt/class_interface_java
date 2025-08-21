public class Rectangle implements Shape {
    private int lenght;
    private int height;

    public Rectangle(int lenght, int height) {
        this.lenght = lenght;
        this.height = height;
    }

    public Rectangle() {
    }

    @Override
    public double CalculateArea() {
        return 2*(lenght+height);
    }
}
