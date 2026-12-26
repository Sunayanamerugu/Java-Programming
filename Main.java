abstract class Polygon {
    abstract double area();
    abstract double perimeter();    
}
class Rectangle extends Polygon{
    double length, breadth;
    void getDimensions(double l, double b){
        length = l;
        breadth = b;
    }
    double area(){
        return length * breadth;
    }
    double perimeter(){
        return 2 * (length + breadth);
    }
}
class Square extends Polygon{
    double side;
    void getDimensions(double s){
        side = s;
    }
    double area(){
        return side * side;
    }
    double perimeter(){
        return 4 * side;
    }
}
class Triangle extends Polygon{
    double a, b, c;
    void getDimensions(double x, double y, double z){
        a=x; b=y; c=z;
    }
    double area(){
        //using heron's formula
        double s = (a+b+c)/2;
        return Math.sqrt(s *(s-a)*(s-b)*(s-c));
    }
    double perimeter(){
        return a+b+c;
    }
}
public class Main{
    public static void main(String [] args){
        Polygon p; //abstract class reference (polymorphism)

        Rectangle r = new Rectangle();
        r.getDimensions(5, 3);
        p = r;
        System.out.println("Rectangle Area: " + p.area());
        System.out.println("Rectangle Perimeter: " + p.perimeter());

        Square s = new Square();
        s.getDimensions(4);
        p = s;
        System.out.println("\nSquare Area: " + p.area());
        System.out.println("Square Perimeter: " + p.perimeter());

        Triangle t = new Triangle();
        t.getDimensions(3, 4, 5);
        p = t;
        System.out.println("\nTriangle Area: " + p.area());
        System.out.println("Triangle Perimeter: " + p.perimeter());
    }
}