
import java.util.Scanner;

public class NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer count = 0;
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else {
				count++;
			}
		}
		System.out.println("Number of numbers: " + count);
    }
}
