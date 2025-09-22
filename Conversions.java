package Lab6;

import java.util.Scanner;

public class Conversions {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("A - convert pounds to kilos\n" + "B - convert kilos to pounds\n"
				+ "C - convert kilometers to miles\n" + "D - convert miles to kilometers\n"
				+ "E - convert Celsius to Fahrenheit\n" + "F - convert Fahrenheit to Celsius\n" + "Q – Quit");
		while (true) {
			System.out.print("Enter your option: ");
			String a = scanner.next();

			if (a.equalsIgnoreCase("q")) {
				System.out.println();
				System.out.println("Goodbye!");
				break;
			}
			if (a.equalsIgnoreCase("a")) {
				System.out.print("Enter a quantity in pounds: ");
				int pound = scanner.nextInt();
				double kg = pound / 2.205;
				System.out.printf("%d pounds is %.4f kgs\n", pound, kg);
				System.out.println();
			}
			if (a.equalsIgnoreCase("b")) {
				System.out.print("Enter a quantity in kilos: ");
				int kg = scanner.nextInt();
				double pound = kg * 2.205;
				System.out.printf("%d kgs is %.4f pounds\n", kg, pound);
				System.out.println();
			}
			if (a.equalsIgnoreCase("c")) {
				System.out.print("Enter a quantity in kilometers: ");
				int killometer = scanner.nextInt();
				double mile = killometer / 1.609;
				System.out.printf("%d kilometers is %.4f miles\n", killometer, mile);
				System.out.println();
			}
			if (a.equalsIgnoreCase("d")) {
				System.out.print("Enter a quantity in miles: ");
				int mile = scanner.nextInt();
				double kilometer = mile * 1.609;
				System.out.printf("%d miles is %.4f kilometers\n", mile, kilometer);
				System.out.println();
			}
			if (a.equalsIgnoreCase("e")) {
				System.out.print("Enter a quantity in Celsius: ");
				int celsius = scanner.nextInt();
				double Fahrenheit = (celsius * 9.0 / 5) + 32;
				System.out.printf("%d celsius is %.4f fahrenheit\n", celsius, Fahrenheit);
				System.out.println();
			}
			if (a.equalsIgnoreCase("f")) {
				System.out.print("Enter a quantity in Fahrenheit: ");
				int Fahrenheit = scanner.nextInt();
				double celsius = (Fahrenheit - 32) * 5.0 / 9;
				System.out.printf("%d fahrenheit is %.4f celsius\n", Fahrenheit, celsius);
				System.out.println();
			}
		}
	}
}
