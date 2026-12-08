import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int[] degree;
	static int n, u, v;
	static ArrayList<Integer>[] graph;
	static Queue<Integer> q;
	static boolean[] check, early;

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		n = Integer.parseInt(br.readLine());
		degree = new int[n + 1];
		graph = new ArrayList[n + 1];
		check = new boolean[n + 1];
		early = new boolean[n + 1];

		for (int i = 1; i <= n; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 1; i <= n - 1; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			u = Integer.parseInt(st.nextToken());
			v = Integer.parseInt(st.nextToken());
			graph[u].add(v);
			graph[v].add(u);
			degree[u]++;
			degree[v]++;
		}
		q = new ArrayDeque<>();

		for (int i = 1; i <= n; i++) {
			if (degree[i] == 1) {
				q.offer(i);

			}
		}

		while (!q.isEmpty()) {
			int cur = q.poll();
			if (check[cur]) continue;
			check[cur] = true;
			for (int next : graph[cur]) {
				if (check[next]) continue;
				if (!early[cur]) early[next] = true;

				degree[next]--;

				if (degree[next] == 1) {
					q.offer(next);
				}
			}
		}
		int answer = 0;
		for (int i = 1; i <= n; i++) {
			if (early[i]) answer++;
		}
		System.out.println(answer);
	}
}
