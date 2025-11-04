import java.util.*;
public class Week5_Strings {
	static void sortStrings() {
		Scanner sc = new Scanner(System.in);
		System.out.print("How many strings? ");
		int n = sc.nextInt(); sc.nextLine();
		String[] arr = new String[n];
		for (int i=0;i<n;i++) arr[i]=sc.nextLine();
		Arrays.sort(arr);
		System.out.println("Sorted: " + Arrays.toString(arr));
	}
	static void deleteChar() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter string: "); String s = sc.nextLine();
		System.out.print("Index to delete: "); int idx = sc.nextInt();
		StringBuffer sb = new StringBuffer(s);
		if (idx>=0 && idx<sb.length()) sb.deleteCharAt(idx);
		System.out.println("Result: " + sb.toString());
	}
	public static void main(String[] args) {
		System.out.println("1)Sort strings 2)Delete char");
		int ch = new Scanner(System.in).nextInt();
		if (ch==1) sortStrings(); else deleteChar();
	}
}
