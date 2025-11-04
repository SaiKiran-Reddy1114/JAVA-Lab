import java.util.*;
class MyException extends Exception { MyException(String s){ super(s); } }
public class Week9_ExceptionHandling {
	static void multipleCatch() {
		try {
			int[] a = new int[2];
			a[5] = 10; // will throw
		} catch (ArrayIndexOutOfBoundsException ex) {
			System.out.println("Array index error: " + ex.getMessage());
		} catch (Exception ex) {
			System.out.println("General exception");
		}
	}
	static void builtInAndUser() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter positive int: ");
		try {
			int n = Integer.parseInt(sc.nextLine());
			if (n < 0) throw new MyException("Negative not allowed");
			System.out.println("You entered: " + n);
		} catch (MyException me) {
			System.out.println("User-defined: " + me.getMessage());
		} catch (NumberFormatException ne) {
			System.out.println("Number format error");
		}
	}
	public static void main(String[] args) {
		multipleCatch();
		builtInAndUser();
	}
}
