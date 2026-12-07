import java.util.Scanner;

public class Main {
	static int n;
	static boolean[] dp;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		n = sc.nextInt();
		dp = new boolean[n + 5];

		dp[1] = false;
		dp[2] = true;
		dp[3] = false;
		dp[4] = true;

		for (int i = 5; i <= n; i++) {
			if (!dp[i - 1] || !dp[i - 3] || !dp[i - 4]) dp[i] = true;
			else dp[i] = false;
		}
		if (dp[n]) System.out.println("SK");
		else System.out.println("CY");
	}
}
