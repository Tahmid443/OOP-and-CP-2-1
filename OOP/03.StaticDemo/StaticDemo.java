// File: StaticDemo.java
class Counter {
    static int count = 0;             // static variable (shared)
    int instanceVar = 0;              // non-static variable (per object)

    static {                          // static block (runs once, at class load)
        System.out.println("Static block executed.");
        count = 100;
    }

    Counter() { count++; instanceVar++; }

    static void showCount() {         // static method
        System.out.println("Static count = " + count);
    }

    void showInstance() {
        System.out.println("Instance var = " + instanceVar);
    }
}

public class StaticDemo {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter.showCount();          // called via class name
        c1.showInstance();
        c2.showInstance();
    }
}