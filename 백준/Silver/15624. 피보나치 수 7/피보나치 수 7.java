import java.util.Scanner;

public class Main {
	static final long mod = 1000000007;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		long n = sc.nextLong();

		long[] result = fibo(n);

		
		long answer = result[0];
		
		System.out.println(answer);

	}

	static long[] fibo(long n) {
		if (n == 0) return new long[] { 0, 1 };

		long[] half = fibo(n / 2);

		long a = half[0];
		long b = half[1];

		long c = (a * (2 * b - a + mod)) % mod;
		long d = (a * a + b * b) % mod;

		if (n % 2 == 0) return new long[] { c, d };
		else return new long[] { d, (c + d) % mod };
	}
}
