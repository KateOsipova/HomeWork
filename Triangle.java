public class Triangle implements Shapes {
    private String fillColor;
    private String borderColor;
    private double a, b, c, h;

    public Triangle(double a, double b, double c, double h, String fillColor, String borderColor) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.h = h;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public double getArea() {
        return a * h / 2;
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}
