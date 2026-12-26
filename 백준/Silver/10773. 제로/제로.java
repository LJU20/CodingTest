import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Deque<Integer> dq = new ArrayDeque<>();
		int k = sc.nextInt();
		for (int i = 0; i < k; i++) {
			int n = sc.nextInt();
			if (n == 0) dq.pollLast();
			else dq.add(n);
		}

		int sum = 0;
		for (int a : dq) {
			sum += a;
		}
		System.out.println(sum);
	}
}
