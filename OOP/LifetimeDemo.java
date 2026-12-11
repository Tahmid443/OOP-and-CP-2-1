// File: LifetimeDemo.java
class Test {
    int id;
    Test(int id) { this.id = id; System.out.println("Object " + id + " created"); }
    protected void finalize() { System.out.println("Object " + id + " garbage collected"); }
}

public class LifetimeDemo {
    public static void main(String[] args) {
        Test t1 = new Test(1);        // active reference
        Test t2 = new Test(2);
        Test t3 = new Test(3);

        t2 = null;                    // null reference -> object 2 becomes abandoned/garbage
        t3 = t1;                      // object 3 abandoned, t1 & t3 share object 1
        // Object 1 now has TWO references (t1, t3) -> reachable & active

        System.gc();                  // request GC
        System.out.println("t1 -> " + t1.id + ", t3 -> " + t3.id);
        System.out.println("End of main");
    }
}