// File: OverrideOverloadDemo.java
class Parent {
    void display() { System.out.println("Parent display"); }
    void display(int x) { System.out.println("Parent display(int): " + x); } // overload
}

class Child extends Parent {
    @Override
    void display() {                                    // overriding
        System.out.println("Child display (overridden)");
    }
    void display(String s) { System.out.println("Child display(String): " + s); } // overload
}

public class OverrideOverloadDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();            // overriding -> Child version
        c.display(10);          // overloaded (inherited) -> Parent version
        c.display("Hi");        // overloaded -> Child version
    }
}