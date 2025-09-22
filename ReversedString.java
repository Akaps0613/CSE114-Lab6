package Lab6;

import java.util.Scanner;

public class ReversedString {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String x = scanner.nextLine();
		int length = x.length();
		String answer = "";
		for (int i = length - 1; i >= 0; i--) {
			answer += x.charAt(i);
		}
		System.out.print("Reversed String: " + answer);
	}

}
