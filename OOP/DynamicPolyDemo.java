// File: DynamicPolyDemo.java
class Vehicle {
    void run() { System.out.println("Vehicle is running"); }
}
class Bike extends Vehicle {
    @Override void run() { System.out.println("Bike is running safely"); }
}
class Car extends Vehicle {
    @Override void run() { System.out.println("Car is running smoothly"); }
}

public class DynamicPolyDemo {
    public static void main(String[] args) {
        Vehicle v;                 // parent reference
        v = new Bike(); v.run();   // resolved at RUNTIME -> Bike
        v = new Car();  v.run();   // resolved at RUNTIME -> Car
    }
}