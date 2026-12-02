interface Shape { int getArea();
    }
class Rectangle implements Shape { private final int width,height;
    Rectangle(int w,int h){width=w;height=h;} public int getArea(){return width*height;} }
class Square implements Shape { private final int side;
    Square(int s){side=s;} public int getArea(){return side*side;} }

public class Main {
    public static void main(String[] args) {
        Shape s=new Square(3);
        Shape r=new Rectangle(3,4);
        System.out.println("Square Area : "+s.getArea());
        System.out.println("Rectangle Area : "+r.getArea());
        if(s.getArea()!=9||r.getArea()!=12)throw new AssertionError();
    }
}
