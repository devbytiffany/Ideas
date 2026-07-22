package Shapes;

public class Rectangle extends Shape {
    double width, height;

    Rectangle(double width, double height){
        super("Rectangle");
        this.width = width;
        this.height= height;
    }

    double area(){
        return width * height;
    }
}
