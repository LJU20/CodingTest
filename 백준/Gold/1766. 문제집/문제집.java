import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	static int[] indegree;
	static int n, m;
	static ArrayList<Integer>[] graph;
	static PriorityQueue<Integer> pq;

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		indegree = new int[n + 1];
		graph = new ArrayList[n + 1];

		for (int i = 1; i <= n; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 1; i <= m; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			graph[a].add(b);
			indegree[b]++;
		}
		pq = new PriorityQueue<>();

		for (int i = 1; i <= n; i++) {
			if (indegree[i] == 0) {
				pq.offer(i);
			}
		}

		while (!pq.isEmpty()) {
			int cur = pq.poll();
			System.out.print(cur + " ");
			for (int next : graph[cur]) {
				indegree[next]--;
				if (indegree[next] == 0) {
					pq.offer(next);
				}
			}
		}
	}
}
