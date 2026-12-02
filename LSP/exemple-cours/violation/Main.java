class Rectangle { protected int width,height;
    public void setWidth(int w){width=w;} public void setHeight(int h){height=h;} public int getArea(){return width*height;} }
class Square extends Rectangle {
    public void setWidth(int w){super.setWidth(w);super.setHeight(w);} public void setHeight(int h){super.setWidth(h);super.setHeight(h);} }

public class Main {
    public static void main(String[] args) {
        Rectangle r=new Rectangle();
        r.setWidth(5);
        r.setHeight(4);
        System.out.println("Rectangle : "+r.getArea());
        Rectangle s=new Square();
        s.setWidth(5);
        s.setHeight(4);
        System.out.println("Carré : "+s.getArea()+" (20 attendu selon le contrat)");
        if(s.getArea()!=20)System.out.println("Violation constatée");
    }
}
