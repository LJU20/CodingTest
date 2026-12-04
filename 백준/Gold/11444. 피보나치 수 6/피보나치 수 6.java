import java.util.Scanner;

public class Main {
	static final long mod = 1000000007;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		long n = sc.nextLong();

		long[][] arr = { { 1, 1 }, { 1, 0 } };
		long[][] result = power(arr, n);

		long answer = result[0][1];
		System.out.println(answer);

	}

	static long[][] power(long[][] a, long n) {
		if (n == 1) return a;

		long[][] half = power(a, n / 2);

		long[][] result = multiply(half, half);

		if (n % 2 == 1) result = multiply(result, a);

		return result;

	}

	static long[][] multiply(long[][] a, long[][] b) {
		long[][] result = new long[2][2];

		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				for (int k = 0; k < 2; k++) {
					result[i][j] += a[i][k] * b[k][j];
					result[i][j] %= mod;
				}
			}
		}
		return result;
	}
}
