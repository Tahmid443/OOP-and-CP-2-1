// File: ConstructorDemo.java
class Student {
    int id;
    String name;

    Student() {                       // Default constructor
        id = 0; name = "Unknown";
    }

    Student(int id, String name) {    // Parameterized constructor
        this.id = id; this.name = name;
    }

    Student(Student s) {              // Copy constructor (manual)
        this.id = s.id; this.name = s.name;
    }

    void show() { System.out.println(id + " - " + name); }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Student a = new Student();
        Student b = new Student(101, "Rahim");
        Student c = new Student(b);
        a.show(); b.show(); c.show();
    }
}