import java.math.BigInteger;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		BigInteger[] result = fibo(n);

		System.out.println(result[0]);
	}

	static BigInteger[] fibo(int n) {
		if (n == 0) return new BigInteger[] { BigInteger.ZERO, BigInteger.ONE };

		BigInteger[] half = fibo(n / 2);

		BigInteger a = half[0];
		BigInteger b = half[1];

		BigInteger c = a.multiply(BigInteger.valueOf(2).multiply(b).subtract(a));
		BigInteger d = a.multiply(a).add(b.multiply(b));

		if (n % 2 == 0) return new BigInteger[] { c, d };
		else return new BigInteger[] { d, c.add(d) };
	}
}
