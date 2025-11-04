import java.util.*;
public class Week3_Arrays {
	static int binarySearch(int[] a, int key) {
		int l=0,r=a.length-1;
		while (l<=r) {
			int m = l + (r-l)/2;
			if (a[m]==key) return m;
			if (a[m] < key) l = m+1; else r = m-1;
		}
		return -1;
	}
	static void bubbleSort(int[] a) {
		for (int i=0;i<a.length-1;i++) for (int j=0;j<a.length-1-i;j++) if (a[j]>a[j+1]) { int t=a[j]; a[j]=a[j+1]; a[j+1]=t;}
	}
	static int[] mergeSort(int[] a) {
		if (a.length <=1) return a;
		int mid = a.length/2;
		int[] L = mergeSort(Arrays.copyOfRange(a,0,mid));
		int[] R = mergeSort(Arrays.copyOfRange(a,mid,a.length));
		int[] res = new int[a.length]; int i=0,j=0,k=0;
		while (i<L.length && j<R.length) res[k++] = (L[i]<=R[j])? L[i++] : R[j++];
		while (i<L.length) res[k++] = L[i++]; while (j<R.length) res[k++] = R[j++];
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n:");
		int n = sc.nextInt();
		int[] a = new int[n];
		System.out.println("Enter elements:");
		for (int i=0;i<n;i++) a[i]=sc.nextInt();
		System.out.println("1)BinarySearch 2)BubbleSort 3)MergeSort");
		int ch = sc.nextInt();
		if (ch==1) {
			Arrays.sort(a);
			System.out.print("Key: "); int key = sc.nextInt();
			System.out.println("Index: " + binarySearch(a,key));
		} else if (ch==2) {
			bubbleSort(a); System.out.println(Arrays.toString(a));
		} else {
			System.out.println(Arrays.toString(mergeSort(a)));
		}
	}
}
