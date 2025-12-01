package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 2, 542, 23, 1 };
		System.out.println(pairwiseDifferent(a));
	}

	public static boolean pairwiseDifferent(int[] someNumbers) {
		for (int i = 0; i < someNumbers.length; i++) {
			for (int j = i + 1; j < someNumbers.length; j++) {
				if (someNumbers[i] == someNumbers[j]) {
					return false;
				}
			}
		}
		return true;
	}
}
