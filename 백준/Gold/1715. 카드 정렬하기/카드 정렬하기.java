import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		PriorityQueue<Integer> pq = new PriorityQueue<>();

		int result = 0;

		for (int i = 0; i < n; i++) {
			pq.offer(sc.nextInt());
		}

		while (pq.size() != 1) {
			int n1 = pq.poll();
			int n2 = pq.poll();
			int next = n1 + n2;

			result += next;
			pq.offer(next);
		}
		System.out.println(result);
	}
}
