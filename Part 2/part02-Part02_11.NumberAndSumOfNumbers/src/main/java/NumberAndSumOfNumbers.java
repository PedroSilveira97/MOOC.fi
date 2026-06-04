
import java.util.Scanner;

public class NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer sum = 0;
		Integer count = 0;
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else {
				count++;
				sum = sum + n;
			}
		}
		System.out.println("Number of numbers: " + count);
		System.out.println("Sum of the numbers: " + sum);
    }
}
