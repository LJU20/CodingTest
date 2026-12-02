import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Main {
	static int n;
	static char[][] map;
	static int[] dr = { -1, 1, 0, 0 };
	static int[] dc = { 0, 0, -1, 1 };
	static ArrayList<int[]> list;

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());

		map = new char[n][n];
		list = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			for (int j = 0; j < n; j++) {
				map[i][j] = st.nextToken().charAt(0);
				if (map[i][j] == 'T') list.add(new int[] { i, j });
			}
		}

		if (setWall(0, 0)) System.out.println("YES");
		else System.out.println("NO");
	}

	static boolean check() {
		for (int[] t : list) {
			int r = t[0];
			int c = t[1];

			for (int d = 0; d < 4; d++) {
				int nr = r + dr[d];
				int nc = c + dc[d];

				while (true) {

					if (nr < 0 || nr >= n || nc < 0 || nc >= n) break;

					if (map[nr][nc] == 'O') break;

					if (map[nr][nc] == 'S') return false;

					nr += dr[d];
					nc += dc[d];

				}
			}
		}
		return true;
	}

	static boolean setWall(int start, int cnt) {
		if (cnt == 3) return check();

		int size = n * n;
		for (int i = start; i < size; i++) {
			int r = i / n;
			int c = i % n;
			if (map[r][c] != 'X') continue;

			map[r][c] = 'O';
			if (setWall(i + 1, cnt + 1)) return true;
			map[r][c] = 'X';
		}
		return false;
	}
}
