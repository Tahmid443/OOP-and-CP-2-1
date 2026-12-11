// File: AllInOne.java
abstract class Employee {
    static int count = 0;                       // static variable
    private String name;                        // encapsulation
    final int ID;                               // final variable

    static { System.out.println("Static block: Employee class loaded"); }

    Employee(String name, int id) {             // constructor
        this.name = name; this.ID = id; count++;
    }

    abstract double salary();                   // abstract method
    void show() { System.out.println(ID + " - " + name + " : " + salary()); }
    static int getCount() { return count; }     // static method
}

class Manager extends Employee {                // single inheritance
    Manager(String n, int id) { super(n, id); }
    @Override double salary() { return 80000; }
}

class Developer extends Employee {
    Developer(String n, int id) { super(n, id); }
    @Override double salary() { return 60000; }
}

public class AllInOne {
    public static void main(String[] args) {
        Employee[] emps = { new Manager("Rahim", 1), new Developer("Karim", 2) };
        for (Employee e : emps) e.show();       // enhanced for + dynamic dispatch
        System.out.println("Total employees: " + Employee.getCount());
    }
}