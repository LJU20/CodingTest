import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int n, k;
	static ArrayList<Integer>[] graph;
	static Queue<Integer> q;
	static boolean[] visited;

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());
		k = Integer.parseInt(br.readLine());
		graph = new ArrayList[n + 1];
		visited = new boolean[n + 1];
		q = new ArrayDeque<>();
		
		for (int i = 1; i <= n; i++) {
			graph[i] = new ArrayList<>();
		}

		for (int i = 0; i < k; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());

			graph[a].add(b);
			graph[b].add(a);
		}
		
		int cnt = 0;
		
		q.offer(1);
		while (!q.isEmpty()) {
			int cur = q.poll();
			visited[cur]= true;
			for (int com : graph[cur]) {
				if(visited[com]) continue;
				visited[com] = true;
				q.offer(com);
				cnt++;
			}
		}
		System.out.println(cnt);
	}
}
