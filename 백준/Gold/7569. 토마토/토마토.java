import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static int m, n, o;
	static int[][][] box;
	static int[] dr = { -1, 1, 0, 0, 0, 0 };
	static int[] dc = { 0, 0, -1, 1, 0, 0 };
	static int[] dh = { 0, 0, 0, 0, -1, 1 };
	static Queue<int[]> q;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		m = Integer.parseInt(st.nextToken());
		n = Integer.parseInt(st.nextToken());
		o = Integer.parseInt(st.nextToken());

		box = new int[o][n][m];
		q = new ArrayDeque<>();
		for (int k = 0; k < o; k++) {
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < m; j++) {
					box[k][i][j] = Integer.parseInt(st.nextToken());
					if (box[k][i][j] == 1) {
						q.offer(new int[] { k, i, j });
					}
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
				int h = cur[0];
				int r = cur[1];
				int c = cur[2];

				for (int d = 0; d < 6; d++) {
					int nh = h + dh[d];
					int nr = r + dr[d];
					int nc = c + dc[d];

					if (nh < 0 || nh >= o || nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
					if (box[nh][nr][nc] != 0) continue;
					box[nh][nr][nc] = 1;
					q.offer(new int[] { nh, nr, nc });
				}
			}
		}
		return time;
	}

	static int check() {
		int answer = bfs();
		for (int k = 0; k < o; k++) {
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < m; j++) {
					if (box[k][i][j] == 0) return -1;
				}
			}
		}

		return answer;
	}
}
