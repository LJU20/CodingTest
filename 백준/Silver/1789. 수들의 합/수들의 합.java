import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		long s = sc.nextLong();
		long result = 0;
		long cnt = 0;

		for (long i = 1;; i++) {
			result = i * (i + 1) / 2;

			if (result > s) {
				cnt = i - 1;
				break;
			}
		}
		System.out.println(cnt);
	}
}
