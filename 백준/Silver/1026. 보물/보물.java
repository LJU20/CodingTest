import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static int n;
	static int[] a, b;
	static boolean[] visited;

	public static void main(String[] args) throws NumberFormatException, IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());
		a = new int[n];
		b = new int[n];
		visited = new boolean[n];

		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			a[i] = Integer.parseInt(st.nextToken());
		}

		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			b[i] = Integer.parseInt(st.nextToken());
		}

		Arrays.sort(a);

		int sum = 0;
		for (int i = 0; i < n; i++) {
			sum += a[i] * maxNum();
		}
		System.out.println(sum);
	}

	static int maxNum() {
		int max = Integer.MIN_VALUE;
		int idx = 0;
		for (int i = 0; i < n; i++) {
			if (b[i] > max && !visited[i]) {
				max = b[i];
				idx = i;
			}
		}
		visited[idx] = true;
		return max;
	}
}
