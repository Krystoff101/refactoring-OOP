package lessons;

public class Rectangle extends Shape{

    double length;
    double width;

    Rectangle(double length, double  width){
        this.length = length;
        this.length = width;

    }
    @Override
    double area(){
        return length * width;
    }
}
