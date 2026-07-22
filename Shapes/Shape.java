package Shapes;

public abstract class Shape implements Comparable2 {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    void describe() {
        System.out.println(name + " has area: " + area());
    }

    public int compareSize(Shape other) {
        return Double.compare(this.area(), other.area());
    }
}