// File: AbstractDemo.java
abstract class Shape {
    abstract double area();                    // abstract method
    void describe() { System.out.println("I am a shape"); }  // concrete method
}

class Circle extends Shape {
    double r = 5;
    double area() { return Math.PI * r * r; }
}

class Rect extends Shape {
    double l = 4, w = 3;
    double area() { return l * w; }
}

public class AbstractDemo {
    public static void main(String[] args) {
        Shape s;
        s = new Circle(); s.describe(); System.out.println("Circle area: " + s.area());
        s = new Rect();   s.describe(); System.out.println("Rect area: " + s.area());
    }
}