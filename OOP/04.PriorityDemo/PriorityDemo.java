// File: PriorityDemo.java
class Order {
    static int a = init("Static variable 'a' initialized");
    static { System.out.println("Static block 1"); }
    static int b = init("Static variable 'b' initialized");
    static { System.out.println("Static block 2"); }

    int instanceVar = init("Instance variable initialized (on object creation)");

    static int init(String msg) {
        System.out.println(msg);
        return 10;
    }

    static void staticMethod() {
        System.out.println("Static method called");
    }

    void nonStaticMethod() {
        System.out.println("Non-static method called");
    }
}

public class PriorityDemo {
    public static void main(String[] args) {
        System.out.println("main() started");
        Order.staticMethod();
        Order o = new Order();        // instance var initialized here
        o.nonStaticMethod();
    }
}