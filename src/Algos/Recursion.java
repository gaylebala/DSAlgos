package Algos;

public class Recursion {

	static int[] arr = { 12, 2, 30, 13, 5 };

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int value = sumofdigits(arr.length - 1);
		System.out.println(value);
	}

	private static int sumofdigits(int n) {
		// TODO Auto-generated method stub

		if (n == 0)
			return arr[n];

		return arr[n] + sumofdigits(n - 1);

	}

}
