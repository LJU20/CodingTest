import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int[] dr = { -1, 1, 0, 0 };
		int[] dc = { 0, 0, -1, 1 };

		int[][] map = new int[n + 1][m + 1];
		int answer = 0;

		for (int i = 1; i <= n; i++) {
			String str = br.readLine();
			for (int j = 1; j <= m; j++) {
				map[i][j] = str.charAt(j - 1) - '0';
			}
		}
		Queue<int[]> q = new ArrayDeque<>();
		q.offer(new int[] { 1, 1, 1 });
		map[1][1] = 0;

		while (!q.isEmpty()) {
			int[] cur = q.poll();
			int cr = cur[0];
			int cc = cur[1];
			int dist = cur[2];
			if (cr == n && cc == m) answer = dist;

			for (int d = 0; d < 4; d++) {
				int nr = cr + dr[d];
				int nc = cc + dc[d];
				if (nr < 1 || nr > n || nc < 1 || nc > m) continue;

				if (map[nr][nc] == 0) continue;
				q.offer(new int[] { nr, nc, dist + 1 });
				map[nr][nc] = 0;
			}
		}
		System.out.println(answer);
	}
}
