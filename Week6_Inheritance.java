import java.util.*;
class Animal { void eat(){ System.out.println("Animal eats"); } }
class Dog extends Animal { void bark(){ System.out.println("Dog barks"); } }
class Puppy extends Dog { void weep(){ System.out.println("Puppy weeps"); } }

abstract class Shape { abstract double area(); }
class Circle extends Shape { double r; Circle(double r){ this.r=r; } double area(){ return Math.PI*r*r; } }
class Rectangle extends Shape { double w,h; Rectangle(double w,double h){this.w=w;this.h=h;} double area(){return w*h;} }

public class Week6_Inheritance {
	public static void main(String[] args) {
		Animal a = new Animal(); Dog d = new Dog(); Puppy p = new Puppy();
		a.eat(); d.eat(); d.bark(); p.eat(); p.bark(); p.weep();
		Shape s1 = new Circle(2.0); Shape s2 = new Rectangle(3,4);
		System.out.println("Circle area: "+s1.area()+", Rectangle area: "+s2.area());
	}
}
