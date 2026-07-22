package Shapes;

public class Circle extends Shape{
    double radius;

    Circle(double radius){
        super("Circle");
        this.radius= radius;
    }

    double area(){
        return Math.PI*radius*radius;
    }
}
