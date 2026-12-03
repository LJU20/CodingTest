import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	static int n, m;
	static int[] dist;
	static ArrayList<Vertex>[] list;
	static final int INF = Integer.MAX_VALUE;

	static class Vertex implements Comparable<Vertex> {

		int to;
		int cost;

		public Vertex(int to, int cost) {
			this.to = to;
			this.cost = cost;
		}

		@Override
		public int compareTo(Vertex o) {
			return Integer.compare(this.cost, o.cost);
		}

	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());

		list = new ArrayList[n + 1];
		for (int i = 1; i <= n; i++) {
			list[i] = new ArrayList<>();
		}

		for (int i = 0; i < m; i++) {
			st = new StringTokenizer(br.readLine());

			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());
			int cost = Integer.parseInt(st.nextToken());

			list[from].add(new Vertex(to, cost));
			list[to].add(new Vertex(from, cost));

		}
		int answer = dijk();
		System.out.println(answer);
	}

	static int dijk() {
		PriorityQueue<Vertex> pq = new PriorityQueue<>();

		dist = new int[n + 1];
		Arrays.fill(dist, INF);

		dist[1] = 0;
		pq.offer(new Vertex(1, 0));

		while (!pq.isEmpty()) {
			Vertex cur = pq.poll();

			int to = cur.to;
			int cost = cur.cost;

			if (cost < dist[to]) continue;

			for (Vertex next : list[to]) {
				int nextCost = cost + next.cost;

				if (nextCost < dist[next.to]) {
					dist[next.to] = nextCost;
					pq.offer(new Vertex(next.to, nextCost));
				}
			}
		}

		return dist[n];
	}
}