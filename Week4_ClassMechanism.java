import java.util.*;
class Person {
	String name; int age; String qualification;
	Person() { name="Unknown"; age=0; qualification="None"; }
	Person(String n, int a) { name=n; age=a; qualification="None"; }
	Person(String n, int a, String q) { name=n; age=a; qualification=q; }
	void personalDetails() { System.out.println("Name: "+name+" Age: "+age); }
	void qualificationDetails() { System.out.println("Qualification: "+qualification); }
	// method overloading
	int add(int a,int b){ return a+b; }
	double add(double a,double b){ return a+b; }
	String add(String a,String b){ return a+b; }
}
public class Week4_ClassMechanism {
	public static void main(String[] args) {
		Person p1 = new Person("Alice", 21, "B.Sc");
		p1.personalDetails(); p1.qualificationDetails();
		Person p2 = new Person("Bob", 19);
		p2.personalDetails(); p2.qualificationDetails();
		Person p3 = new Person();
		p3.personalDetails();
		System.out.println("Overloaded add: " + p1.add(2,3) + ", " + p1.add(2.5,3.1) + ", " + p1.add("a","b"));
	}
}
