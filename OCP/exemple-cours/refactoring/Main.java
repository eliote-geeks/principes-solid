interface Shape { double calculateArea();
    }
class Rectangle implements Shape { private final double width,height;
    Rectangle(double w,double h){width=w;height=h;} public double calculateArea(){return width*height;} }
class Circle implements Shape { private final double radius;
    Circle(double r){radius=r;} public double calculateArea(){return Math.PI*radius*radius;} }
class AreaCalculator2 { double calculateArea(Shape s){return s.calculateArea();} }

public class Main {
    public static void main(String[] args) {
        AreaCalculator2 c=new AreaCalculator2();
        System.out.println(c.calculateArea(new Rectangle(5,4)));
        System.out.println(c.calculateArea(new Circle(3)));
    }
}
