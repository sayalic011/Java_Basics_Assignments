package Concept_Implementation;

abstract class Shape
{
    abstract void calculateArea();
}
class Circle extends Shape
{
    int r;
    Circle(int r)
    {
        this.r=r;
    }
    void calculateArea()
    {
       double area= 3.14*r*r;
       System.out.println("Area of Circle:"+area);
    }

}
class Rectangle extends Shape
{
    int l,b;
    Rectangle(int l,int b)
    {
        this.l=l;
        this.b=b;
    }
    void calculateArea()
    {
        int area= l*b;
        System.out.println("Area of Rectangle:"+area);
    }
}
public class Area {
    public static void main(String[] args) {
    Shape p1=new Circle(2);
    p1.calculateArea();
    Rectangle r1=new Rectangle(2, 3);
    r1.calculateArea();
        
    }
    
}
