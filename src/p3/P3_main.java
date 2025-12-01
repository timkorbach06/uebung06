package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 23, 8, 2, 45, -23, 9 };
		System.out.println(methode(a));
	}

	public static int methode(int[] a) {
		int max = -1;
		int k = a.length - 1;
		for (int i = 0; i < k; i++) {
			for (int j = 0; j < k; j++) {
				if (a[j] > a[i]) {
					max = a[j];
				}
			}
		}
		return max;
	}
}
