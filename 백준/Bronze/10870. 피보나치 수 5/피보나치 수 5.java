import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int[] result = fibo(n);

		System.out.println(result[0]);
	}

	static int[] fibo(int n) {
		if (n == 0) return new int[] { 0, 1 };

		int[] half = fibo(n / 2);

		int a = half[0];
		int b = half[1];

		int c = a * (2 * b - a);
		int d = a * a + b * b;

		if (n % 2 == 0) return new int[] { c, d };
		else return new int[] { d, c + d };
	}
}
