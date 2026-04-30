package InheritanceEncapsulation;

abstract class Shape{
    private String color;

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public abstract void calculateArea();
}

class Circle extends Shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }
    public void calculateArea(){
        double area = Math.PI * radius * radius;
        System.out.println("Circle Area: "+area);
    }
}
class Rectangle extends Shape{
    private double length , width;

    public Rectangle (double l, double w){
        this.length = l;
        this.width = w;
    }
    public void calculateArea(){
        System.out.println("Rectangle Area: "+(length * width));
    }
}
public class Main8 {
    public static void main(String[] args) {
        Circle c1 = new Circle(3);
        c1.calculateArea();
        c1.setColor("Yellow");
        System.out.println(c1.getColor());
        Rectangle r1 = new Rectangle(2,5);
        r1.calculateArea();
        r1.setColor("Blue");
        System.out.println(r1.getColor());
    }
}
