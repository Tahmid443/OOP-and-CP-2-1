// File: InheritanceDemo.java

// ---- SINGLE ----
class Animal { void eat() { System.out.println("Animal eats"); } }
class Dog extends Animal { void bark() { System.out.println("Dog barks"); } }

// ---- MULTILEVEL ----
class Puppy extends Dog { void weep() { System.out.println("Puppy weeps"); } }

// ---- HIERARCHICAL ----
class Cat extends Animal { void meow() { System.out.println("Cat meows"); } }

// ---- HYBRID (diamond avoided via interfaces) ----
interface A { default void show() { System.out.println("A.show"); } }
interface B { default void show() { System.out.println("B.show"); } }
class Hybrid implements A, B {
    public void show() { A.super.show(); B.super.show(); }  // resolve ambiguity
}

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("--- Single ---");
        Dog d = new Dog(); d.eat(); d.bark();

        System.out.println("--- Multilevel ---");
        Puppy p = new Puppy(); p.eat(); p.bark(); p.weep();

        System.out.println("--- Hierarchical ---");
        Cat c = new Cat(); c.eat(); c.meow();

        System.out.println("--- Hybrid ---");
        Hybrid h = new Hybrid(); h.show();
    }
}