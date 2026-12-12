// File: AreaDemo.java
class Shape {
    double areaTriangle(double b, double h) { return 0.5 * b * h; }
    double areaRectangle(double l, double w) { return l * w; }
    double areaSquare(double s) { return s * s; }
}

public class AreaDemo {
    public static void main(String[] args) {
        // Three objects of the SAME class
        Shape s1 = new Shape();
        Shape s2 = new Shape();
        Shape s3 = new Shape();

        System.out.println("Triangle Area  : " + s1.areaTriangle(10, 5));
        System.out.println("Rectangle Area : " + s2.areaRectangle(10, 5));
        System.out.println("Square Area    : " + s3.areaSquare(5));
    }
}