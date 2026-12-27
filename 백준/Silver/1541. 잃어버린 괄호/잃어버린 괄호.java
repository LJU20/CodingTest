import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String str = br.readLine();
		String[] arr = str.split("\\-");
		int answer = sum(arr[0]);
		for (int i = 1; i < arr.length; i++) {
			answer -= sum(arr[i]);
		}
		System.out.println(answer);
	}

	static int sum(String arr) {
		int total = 0;
		for (String n : arr.split("\\+")) {
			total += Integer.parseInt(n);
		}
		return total;
	}
}
