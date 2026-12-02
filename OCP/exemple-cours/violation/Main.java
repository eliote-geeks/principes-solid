class Rectangle { private final double width,height;
    Rectangle(double w,double h){width=w;height=h;} double getWidth(){return width;} double getHeight(){return height;} }
class Circle { private final double radius;
    Circle(double r){radius=r;} double getRadius(){return radius;} }
class AreaCalculator {
 double calculateArea(Object shape){
  if(shape instanceof Rectangle){Rectangle r=(Rectangle)shape;return r.getWidth()*r.getHeight();}
  if(shape instanceof Circle){Circle c=(Circle)shape;return Math.PI*c.getRadius()*c.getRadius();}
  throw new IllegalArgumentException("Unknown shape");
 }
}

public class Main {
    public static void main(String[] args) {
        AreaCalculator c=new AreaCalculator();
        System.out.println(c.calculateArea(new Rectangle(5,4)));
        System.out.println(c.calculateArea(new Circle(3)));
    }
}
