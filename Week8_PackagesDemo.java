package mypkg;
public class Week8_PackagesDemo {
	protected String prot = "protected value";
	public static void main(String[] args) {
		Helper h = new Helper();
		System.out.println("Using helper from same package: " + h.getMessage());
		// Access protected member from same package
		Week8_PackagesDemo w = new Week8_PackagesDemo();
		System.out.println("Protected field: " + w.prot);
	}
}
class Helper {
	public String getMessage(){ return "Hello from user-defined package class"; }
}
