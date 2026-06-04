
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer count = 0;
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else {
				if (n < 0) {
					count++;
				}
			}
		}
		System.out.println("Number of negative numbers: " + count);
    }
}
