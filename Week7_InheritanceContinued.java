interface Internal { int getInternal(); }
interface External { int getExternal(); }
class Student implements Internal, External {
	int internal, external;
	Student(int i,int e){ internal=i; external=e; }
	public int getInternal(){ return internal; }
	public int getExternal(){ return external; }
	int total(){ return internal + external; }
}
class Base { void show(){ System.out.println("Base show"); } }
class Derived extends Base {
	@Override void show(){ super.show(); System.out.println("Derived show"); }
}
class Animal { void sound(){ System.out.println("Some sound"); } }
class Cat extends Animal { @Override void sound(){ System.out.println("Meow"); } }
public class Week7_InheritanceContinued {
	public static void main(String[] args) {
		System.out.println("super keyword demo:");
		Derived d = new Derived(); d.show();
		System.out.println("Multiple inheritance via interfaces:");
		Student s = new Student(30,70); System.out.println("Total marks: "+s.total());
		System.out.println("Runtime polymorphism:");
		Animal a = new Cat(); a.sound();
	}
}
