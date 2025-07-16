import java.text.DecimalFormat;

public class ShapeApp {
    public static void main(String[] args) {
        Shapes circle = new Circle(5.12, "Желтый", "Красный");
        System.out.println("Круг. Периметр " + format(circle.getPerimeter()) + "; площадь " +
                format(circle.getArea()) + "; цвет фона: " + circle.getFillColor() +
                "; цвет границ: " + circle.getBorderColor() + ".");
        Shapes rectangle = new Rectangle(4.0, 6.5, "Зеленый", "Синий");
        System.out.println("Прямоугольник. Периметр " + format(rectangle.getPerimeter()) + "; площадь " +
                format(rectangle.getArea()) + "; цвет фона: " + rectangle.getFillColor() +
                "; цвет границ: " + rectangle.getBorderColor() + ".");
        Shapes triangle = new Triangle(7.0, 6.5, 2.5, 2.32, "Черный", "Белый");
        System.out.println("Треугольник. Периметр " + format(triangle.getPerimeter()) + "; площадь " +
                format(triangle.getArea()) + "; цвет фона: " + triangle.getFillColor() +
                "; цвет границ: " + triangle.getBorderColor() + ".");
    }

    private static String format(double value) {
        return new DecimalFormat("#.00").format(value);
    }
}
