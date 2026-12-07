import java.util.Scanner;

public class Main {
	static long n;

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		n = sc.nextLong();

		if(n % 5 == 0 || n % 5 == 2) System.out.println("CY");
		else System.out.println("SK");
		
	}
}
