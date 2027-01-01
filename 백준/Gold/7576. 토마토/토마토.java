import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int m, n;
	static int[][] box;
	static boolean[][] visited;
	static int[] dr = { -1, 1, 0, 0 };
	static int[] dc = { 0, 0, -1, 1 };
	static Queue<int[]> q;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		m = Integer.parseInt(st.nextToken());
		n = Integer.parseInt(st.nextToken());

		box = new int[n][m];
		visited = new boolean[n][m];
		q = new ArrayDeque<>();
		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < m; j++) {
				box[i][j] = Integer.parseInt(st.nextToken());
				if (box[i][j] == 1) {
					q.offer(new int[] { i, j });
					visited[i][j] = true;
				}
			}
		}

		System.out.println(check());
	}

	static int bfs() {
		int time = -1;

		while (!q.isEmpty()) {
			time++;
			int size = q.size();
			for (int i = 0; i < size; i++) {
				int cur[] = q.poll();
				int r = cur[0];
				int c = cur[1];

				for (int d = 0; d < 4; d++) {
					int nr = r + dr[d];
					int nc = c + dc[d];

					if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
					if (visited[nr][nc]) continue;
					if (box[nr][nc] == -1) continue;
					box[nr][nc] = 1;
					visited[nr][nc] = true;
					q.offer(new int[] { nr, nc });
				}
			}
		}
		return time;
	}

	static int check() {
		int answer = bfs();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (box[i][j] == 0) return -1;
			}
		}
		return answer;
	}
}
