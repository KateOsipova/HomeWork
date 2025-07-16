public interface Shapes {

    //дефолтный метод реализован, но он лишен смысла для такого набора геометрических фигур
    default double getPerimeter() {
        return 0.0;
    }

    double getArea();

    String getFillColor();

    String getBorderColor();
}
