import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {

	static class Node {
		int r;
		int c;
		int dist;
		int bk;
		int day;

		public Node(int r, int c, int dist, int bk, int day) {
			this.r = r;
			this.c = c;
			this.dist = dist;
			this.bk = bk;
			this.day = day;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int k = Integer.parseInt(st.nextToken());
		int[] dr = { -1, 1, 0, 0 };
		int[] dc = { 0, 0, -1, 1 };

		int[][] map = new int[n + 1][m + 1];
		boolean[][][] visited = new boolean[n + 1][m + 1][k + 1];
		int answer = -1;

		for (int i = 1; i <= n; i++) {
			String str = br.readLine();
			for (int j = 1; j <= m; j++) {
				map[i][j] = str.charAt(j - 1) - '0';
			}
		}
		Queue<Node> q = new ArrayDeque<>();
		q.offer(new Node(1, 1, 1, 0, 1));
		visited[1][1][0] = true;

		while (!q.isEmpty()) {
			Node cur = q.poll();
			int cr = cur.r;
			int cc = cur.c;
			int dist = cur.dist;
			int bk = cur.bk;
			int day = cur.day;

			if (cr == n && cc == m) {
				answer = dist;
				break;

			}

			for (int d = 0; d < 4; d++) {
				int nr = cr + dr[d];
				int nc = cc + dc[d];
				if (nr < 1 || nr > n || nc < 1 || nc > m) continue;

				if (map[nr][nc] == 0 && !visited[nr][nc][bk]) {
					q.offer(new Node(nr, nc, dist + 1, bk, day + 1));
					visited[nr][nc][bk] = true;
				}

				if (map[nr][nc] == 1 && bk < k && !visited[nr][nc][bk + 1] && (day & 1) == 1) {
					q.offer(new Node(nr, nc, dist + 1, bk + 1, day + 1));
					visited[nr][nc][bk + 1] = true;
				}

				if (map[nr][nc] == 1 && bk < k && !visited[nr][nc][bk + 1] && (day & 1) == 0) {
					q.offer(new Node(cr, cc, dist + 1, bk, day + 1));
				}
			}
		}
		System.out.println(answer);
	}
}
