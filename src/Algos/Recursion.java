package Algos;

public class Recursion {

	static int[] arr = { 12, 2, 30, 13, 5 };

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int value = sumofdigits(arr.length - 1);
		System.out.println(value);
		int fact_values = fact(5);
		System.out.println(fact_values);
		int fibonacci_value = fib(8);
		System.out.println(fibonacci_value);
	}

	private static int fib(int n) {
		// TODO Auto-generated method stub
		if (n == 0 || n == 1) {
			return n;
		} else {
			return fib(n - 1) + fib(n - 2);
		}
	}

	private static int fact(int n) {
		// TODO Auto-generated method stub
		if (n == 1) {
			return n;
		} else {
			return n * fact(n - 1);
		}
	}

	private static int sumofdigits(int n) {
		// TODO Auto-generated method stub

		if (n == 0)
			return arr[n];

		return arr[n] + sumofdigits(n - 1);

	}

}
