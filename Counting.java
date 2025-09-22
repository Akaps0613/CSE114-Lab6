package Lab6;

import java.util.Scanner;

public class Counting {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int posCount = 0;
		int nevCount = 0;
		int sum = 0;
		System.out.println("Enter the numbers: ");
		while (true) {
			int number = scanner.nextInt();
			if (number == 0)
				break;
			if (number > 0) {
				posCount++;
			}
			if (number < 0) {
				nevCount++;
			}
			sum += number;
		}
		System.out.println("Number of positive numbers: " + posCount);
		System.out.println("Number of negative numbers: " + nevCount);
		System.out.println("Average: " + (double) sum / ((double)posCount + nevCount));
	}

}
