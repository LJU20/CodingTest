import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int people;
	static ArrayList<Integer>[] graph;
	static int n;
	static int[] arr, party;

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());
		arr = new int[n + 1];
		people = Integer.MAX_VALUE;
		party = new int[n + 1];

		graph = new ArrayList[n + 1];
		for (int i = 1; i <= n; i++) {
			graph[i] = new ArrayList<>();
		}
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 1; i <= n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		for (int i = 1; i <= n; i++) {
			st = new StringTokenizer(br.readLine());
			int num = Integer.parseInt(st.nextToken());
			for (int j = 0; j < num; j++) {
				int a = Integer.parseInt(st.nextToken());
				graph[i].add(a);
			}
		}
		dfs(1);
		if (people == Integer.MAX_VALUE) System.out.println(-1);
		else System.out.println(people);
	}

	static void dfs(int cnt) {
		boolean visited[] = new boolean[n + 1];
		if (cnt == n + 1) {
			if (check(1) == 1 && check(2) == 1) {
				int sum1 = 0;
				int sum2 = 0;
				for (int i = 1; i <= n; i++) {
					if (party[i] == 1) {
						sum1 += arr[i];
					} else sum2 += arr[i];
				}

				int res = Math.abs(sum1 - sum2);
				people = Math.min(people, res);
			}
			return;
		}

		party[cnt] = 1;
		dfs(cnt + 1);
		party[cnt] = 2;
		dfs(cnt + 1);
	}

	static int check(int p) {

		int visited[] = new int[n + 1];
		Queue<Integer> q = new ArrayDeque<>();
		int start = -1;
		int total = 0;

		for (int i = 1; i <= n; i++) {
			if (party[i] == p) {
				start = i;
				total++;
			}
		}
		if (total == 0) return -1;

		q.offer(start);
		visited[start] = 1;
		int count = 1;

		while (!q.isEmpty()) {
			int cur = q.poll();

			for (int next : graph[cur]) {
				if (visited[next] == 1) continue;
				if (party[next] != p) continue;
				visited[next] = 1;
				q.offer(next);
				count++;
			}

		}
		if (count == total) return 1;
		else return 0;
	}
}
