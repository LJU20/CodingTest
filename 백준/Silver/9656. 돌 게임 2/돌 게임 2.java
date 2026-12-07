import java.util.Scanner;

public class Main {
	static int n;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		n = sc.nextInt();
		if (n % 2 == 1) {
			System.out.println("CY");
		} else {
			System.out.println("SK");
		}
	}
}
