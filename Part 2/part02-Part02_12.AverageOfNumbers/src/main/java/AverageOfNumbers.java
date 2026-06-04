
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Double avg = 0.0;
		Integer count = 0;
		Integer sum = 0;
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else {
				sum = sum + n;
				count++;
			}
		}
		avg = (sum * 1.0) / count;
		System.out.println("Average of the numbers: " + avg);
    }
}
