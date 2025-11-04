import java.util.*;
public class Week1_BasicPrograms {
	// fields to show default primitive values
	boolean b; byte by; short s; int i; long l; float f; double d; char c;
	public void printDefaults() {
		System.out.println("boolean: " + b);
		System.out.println("byte: " + by);
		System.out.println("short: " + s);
		System.out.println("int: " + i);
		System.out.println("long: " + l);
		System.out.println("float: " + f);
		System.out.println("double: " + d);
		System.out.println("char (as int): " + (int)c);
	}
	static void quadratic() {
		Scanner sc = new Scanner(System.in);
		System.out.print("a b c: ");
		double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
		double D = b*b - 4*a*c;
		System.out.println("Discriminant D = " + D);
		if (D > 0) {
			double r1 = (-b + Math.sqrt(D)) / (2*a);
			double r2 = (-b - Math.sqrt(D)) / (2*a);
			System.out.println("Two real roots: " + r1 + " , " + r2);
		} else if (D == 0) {
			System.out.println("One real root: " + (-b / (2*a)));
		} else {
			double real = -b / (2*a), imag = Math.sqrt(-D) / (2*a);
			System.out.println("Complex roots: " + real + " +/- " + imag + "i");
		}
	}
	static void bikers() {
		Scanner sc = new Scanner(System.in);
		double[] sp = new double[5];
		System.out.println("Enter speeds of 5 bikers:");
		for (int k=0;k<5;k++) sp[k] = sc.nextDouble();
		double avg = 0; for (double v: sp) avg += v; avg /= 5;
		System.out.println("Average = " + avg + ". Qualifying speeds:");
		for (double v: sp) if (v > avg) System.out.println(v);
	}
	public static void main(String[] args) {
		Week1_BasicPrograms obj = new Week1_BasicPrograms();
		System.out.println("1) Defaults 2) Quadratic 3) Bikers");
		int ch = 1;
		if (args.length>0) ch = Integer.parseInt(args[0]);
		else { System.out.print("Choice: "); ch = new Scanner(System.in).nextInt(); }
		if (ch==1) obj.printDefaults();
		else if (ch==2) quadratic();
		else bikers();
	}
}
