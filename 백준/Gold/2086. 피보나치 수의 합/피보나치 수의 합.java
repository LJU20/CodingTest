import java.util.Scanner;

public class Main {
	static final long mod = 1000000000;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		long a = sc.nextLong();
		long b = sc.nextLong();

		long[] resultA = fibo(a + 1);
		long[] resultB = fibo(b + 2);
		long answer = (resultB[0] - resultA[0] + mod) % mod;
		
		System.out.println(answer);
	}

	static long[] fibo(long n) {
		if (n == 0) return new long[] { 0, 1 };

		long[] half = fibo(n / 2);

		long a = half[0];
		long b = half[1];

		long c = (a * (2 * b - a + mod) % mod) % mod;
		long d = (a * a + b * b) % mod;

		if (n % 2 == 0) return new long[] { c, d };
		else return new long[] { d, (c + d) % mod };
	}
}
