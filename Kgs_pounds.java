package Lab6;

public class Kgs_pounds {

	public static void main(String[] args) {
		System.out.println("Kilograms\tPounds  -----  Pounds\tKilograms");
		for (int i = 1, j = 4; i < 200; i += 2, j++) {
			System.out.printf("%d\t\t%.1f\t\t%d\t%.2f\n", i, i * 2.2, j * 5, (j * 5) / 2.2);
		}
	}

}
