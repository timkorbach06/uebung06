package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {7, 12, 4, 16};
		int[] b = {123, 3, 12, 7};
		int[] c = {1, 54, 84, 9};
		int[] d = {9, 84, 54,1};

		System.out.println(compareArrays(c, d));
	}
	public static boolean compareArrays (int a[], int b[]) {
		if (a.length!=b.length) {
			return false;
		}
		for (int i=0;i < a.length;i++) {
			if (a[i]!=b[b.length-1-i]) {
				return false;
			}
		}
		return true;
	}
}
