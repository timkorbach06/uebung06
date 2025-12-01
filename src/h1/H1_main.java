package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {7, 12, 4, 123};
		int[] b = {123, 4, 12, 7};
		int[] c = {7, 12, 4, 16};
		int[] d = {123, 3, 12, 7};

		System.out.println(isMirrorArray(c, b));
		}

		public static boolean isMirrorArray(int[] a, int[] b) {
		    if (a.length != b.length) {
		        return false;
		    }

		    for (int i = 0; i < a.length; i++) {
		        if (a[i] != b[b.length - 1 - i]) {
		            return false;
		    }
		}

		return true;
	}
}

