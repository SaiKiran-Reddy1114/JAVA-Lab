import java.util.*;
public class Week2_ControlFlow {
	static void primesTo100() {
		boolean[] isPrime = new boolean[101];
		Arrays.fill(isPrime, 2, 101, true);
		for (int p=2;p*p<=100;p++) if (isPrime[p]) for (int q=p*p;q<=100;q+=p) isPrime[q]=false;
		for (int i=2;i<=100;i++) if (isPrime[i]) System.out.print(i + " ");
		System.out.println();
	}
	static void sumEvenFiboUpToN() {
		Scanner sc = new Scanner(System.in);
		System.out.print("N: ");
		int N = sc.nextInt();
		long a=1,b=2,sum=0;
		if (N>=2) sum+=2;
		while (true) {
			long c = a + b; if (c > N) break;
			if (c % 2 == 0) sum += c;
			a=b; b=c;
		}
		System.out.println("Sum of even Fibonacci terms <= N: " + sum);
	}
	static void isArmstrong() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Number: "); int n = sc.nextInt();
		int tmp = n, sum=0, digits = String.valueOf(Math.abs(n)).length();
		while (tmp!=0) { int d = Math.abs(tmp%10); sum += Math.pow(d, digits); tmp /= 10; }
		System.out.println(n + (sum==n ? " is Armstrong" : " is not Armstrong"));
	}
	public static void main(String[] args) {
		System.out.println("1)Primes 2)Sum Even Fibo 3)Armstrong");
		int ch = new Scanner(System.in).nextInt();
		if (ch==1) primesTo100();
		else if (ch==2) sumEvenFiboUpToN();
		else isArmstrong();
	}
}
