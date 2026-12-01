import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Main {
	static int n, k, min;
	static boolean[] visited;
	static Queue<int[]> q;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		k = sc.nextInt();
		min = Integer.MAX_VALUE;
		visited = new boolean[100001];
		q = new ArrayDeque<>();
		int answer = -1;
		q.offer(new int[] { n, 0 });
		while (!q.isEmpty()) {
			int[] cur = q.poll();
			int r = cur[0];
			int t = cur[1];

			if (r == k) {
				answer = t;
				break;
			}

			if (r < 0 || r > 100000) continue;
			if (visited[r]) continue;

			visited[r] = true;

			q.offer(new int[] { r + 1, t + 1 });
			q.offer(new int[] { r - 1, t + 1 });
			q.offer(new int[] { r * 2, t + 1 });

		}
		System.out.println(answer);
	}
}