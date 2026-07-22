package Shapes;

public class MainShapes {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rect = new Rectangle(4, 6);

        circle.describe();
        rect.describe();

        int result = circle.compareSize(rect);
        if (result > 0) {
            System.out.println("Circle is bigger");
        } else if (result < 0) {
            System.out.println("Rectangle is bigger");
        } else {
            System.out.println("They are equal");
        }
    }
}
