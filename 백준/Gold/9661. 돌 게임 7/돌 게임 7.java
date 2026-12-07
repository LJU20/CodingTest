import java.util.Scanner;

public class Main {
	static long n;
//	static boolean[] dp;

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		n = sc.nextLong();
//		dp = new boolean[69];
//		dp[1] = true;
//		dp[2] = false;
//		dp[3] = true;
//		dp[4] = true;
//		dp[5] = false;
//
//		for (int i = 5; i <= 64; i++) {
//			if (!dp[i - 1] || !dp[i - 4]) dp[i] = true;
//			else dp[i] = false;
//		}
//		for (int i = 1; i <= 64; i++) {
//			if (dp[i]) System.out.println(i + " " + "SK");
//			else System.out.println(i + " " + "CK");
//		}
//		System.out.println(dp[64]);

		if(n % 5 == 0 || n % 5 == 2) System.out.println("CY");
		else System.out.println("SK");
		
	}
}
