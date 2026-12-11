import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

	static class Jewel implements Comparable<Jewel> {

		int w;
		int cost;

		public Jewel(int w, int cost) {
			this.w = w;
			this.cost = cost;
		}

		public int compareTo(Jewel o) {
			return Integer.compare(o.cost, this.cost);
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		PriorityQueue<Jewel> pq = new PriorityQueue<>();

		int n = Integer.parseInt(st.nextToken());
		int k = Integer.parseInt(st.nextToken());
		int[] bag = new int[k];
		Jewel[] jewel = new Jewel[n];

		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			int m = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());

			jewel[i] = new Jewel(m, v);
		}
		for (int i = 0; i < k; i++) {
			int c = Integer.parseInt(br.readLine());
			bag[i] = c;
		}
		Arrays.sort(bag);
		Arrays.sort(jewel, (a, b) -> Integer.compare(a.w, b.w));

		long result = 0;
		int idx = 0;

		for (int i = 0; i < k; i++) {
			while (idx < n && jewel[idx].w <= bag[i]) {
				pq.offer(jewel[idx]);
				idx++;
			}
			if (!pq.isEmpty())
				result += pq.poll().cost;
		}
		System.out.println(result);
	}
}
