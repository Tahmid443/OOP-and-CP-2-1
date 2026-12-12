// File: SuperDemo.java
class ParentP {
    int x = 100;                            // instance variable
    ParentP() { System.out.println("Parent constructor"); }
    ParentP(int v) { System.out.println("Parent parameterized: " + v); }
    void show() { System.out.println("Parent show()"); }
}

class ChildC extends ParentC {
    int x = 200;

    ChildC() {
        super(50);                          // (1) super() -> parent constructor
        System.out.println("Child constructor");
    }

    void display() {
        System.out.println("Child x = " + x);
        System.out.println("Parent x = " + super.x);   // (2) super.x -> parent variable
    }

    @Override
    void show() {
        super.show();                       // (3) super.show() -> parent method
        System.out.println("Child show()");
    }
}

public class SuperDemo {
    public static void main(String[] args) {
        ChildC c = new ChildC();
        c.display();
        c.show();
    }
}