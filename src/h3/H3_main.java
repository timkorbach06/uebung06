package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 7, 12, 4, 123 };
		int[] b = { 123, 4, 12, 7 };
		int[] c = { 7, 12, 4, 16 };
		int[] d = { 123, 3, 12, 7 };

		System.out.println(compareArraysVal(a, b));
	}

	public static boolean compareArraysVal(int a[], int b[]) {
		if (a.length != b.length) {
			return false;
		}

		for (int i = 0; i < a.length; i++) {
			int zähler1 = 0;
			int zähler2 = 0;

			for (int j = 0; j < a.length; j++) {
				if (a[i] == a[j]) {
					zähler1++;
				}
				if (a[i] == b[j]) {
					zähler2++;
				}
			}
			if (zähler1 != zähler2) {
				return false;
			}
		}
		return true;
	}
}
