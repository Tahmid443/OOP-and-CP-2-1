// File: VisibilityDemo.java
class Visibility {
    private int a = 1;               // only within this class
    int b = 2;                       // package-private (default)
    protected int c = 3;             // package + subclasses
    public int d = 4;                // everywhere

    private void privateMethod() { System.out.println("private method"); }
    void defaultMethod() { System.out.println("default method"); }
    protected void protectedMethod() { System.out.println("protected method"); }
    public void publicMethod() { System.out.println("public method"); }

    public void accessAll() {
        System.out.println(a + " " + b + " " + c + " " + d);
        privateMethod(); defaultMethod(); protectedMethod(); publicMethod();
    }
}

public class VisibilityDemo {
    public static void main(String[] args) {
        Visibility v = new Visibility();
        // v.a -> ERROR (private)
        System.out.println("b = " + v.b);
        System.out.println("c = " + v.c);
        System.out.println("d = " + v.d);
        v.accessAll();
    }
}