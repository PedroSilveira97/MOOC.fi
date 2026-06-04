
import java.util.Scanner;

public class SumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer sum = 0;
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else {
				sum = sum + n;
			}
		}
		System.out.println("Sum of the numbers: " + sum);
    }
}
