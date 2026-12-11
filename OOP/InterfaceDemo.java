// File: InterfaceDemo.java
interface Drawable {
    int SIZE = 10;                             // implicitly public static final
    void draw();                               // implicitly public abstract
    default void info() { System.out.println("Drawable interface"); }  // default method
    static void hello() { System.out.println("Static method in interface"); } // static method
}

class CircleD implements Drawable {
    public void draw() { System.out.println("Drawing circle, size=" + SIZE); }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Drawable d = new CircleD();
        d.draw();
        d.info();
        Drawable.hello();
    }
}