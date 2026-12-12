// File: FinalDemo.java
final class FinalClass { }                     // final class cannot be extended

class Base {
    final int MAX = 100;                       // final variable (constant)
    final void show() { System.out.println("Final method — cannot override"); }
}
// class Sub extends FinalClass { }  // ERROR: cannot inherit final class
// class Sub2 extends Base { void show() {} }  // ERROR: cannot override final method

public class FinalDemo {
    public static void main(String[] args) {
        Base b = new Base();
        System.out.println("MAX = " + b.MAX);
        b.show();
        // b.MAX = 200; // ERROR: cannot reassign final
    }
}