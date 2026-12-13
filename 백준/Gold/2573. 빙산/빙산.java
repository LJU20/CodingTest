import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int n, m, time, total;
	static int[][] ice, temp;
	static boolean[][] visited;
	static Queue<int[]> q;
	static int[] dr = { -1, 1, 0, 0 };
	static int[] dc = { 0, 0, -1, 1 };

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		ice = new int[n][m];
		temp = new int[n][m];
		time = 0;
		total = 0;
		q = new ArrayDeque<>();

		for (int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < m; j++) {
				ice[i][j] = Integer.parseInt(st.nextToken());
				if (ice[i][j] > 0) total++;
			}
		}
		while (!div()) {
			time++;
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < m; j++) {
					if (ice[i][j] == 0) continue;
					int cnt = 0;
					for (int d = 0; d < 4; d++) {
						int nr = i + dr[d];
						int nc = j + dc[d];
						if (ice[nr][nc] == 0) cnt++;
					}
					temp[i][j] = cnt;

				}

			}
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < m; j++) {
					if (ice[i][j] == 0) continue;

					ice[i][j] -= temp[i][j];

					if (ice[i][j] <= 0) {
						ice[i][j] = 0;
						total--;
					}
				}
			}
		}
		if (total == 0) System.out.println(0);
		else System.out.println(time);
	}

	static boolean div() {
		if (total == 0) return true;
		visited = new boolean[n][m];
		a: for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (ice[i][j] > 0) {
					q.offer(new int[] { i, j });
					visited[i][j] = true;
					break a;
				}
			}
		}

		int iceCnt = 1;
		while (!q.isEmpty()) {
			int[] cur = q.poll();
			int r = cur[0];
			int c = cur[1];
			for (int d = 0; d < 4; d++) {
				int nr = r + dr[d];
				int nc = c + dc[d];
				if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
				if (ice[nr][nc] == 0) continue;
				if (visited[nr][nc]) continue;
				q.offer(new int[] { nr, nc });
				visited[nr][nc] = true;
				iceCnt++;
			}
		}
		if (iceCnt != total) return true;
		else return false;
	}
}
