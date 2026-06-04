
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer sum = 0;
		Integer count = 0;
		Double avg = 0.0;
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else if (n > 0) {
				sum = sum + n;
				count ++;
			}
		}
		if (count > 0) {
			avg = (1.0 * sum) / count;
			System.out.println(avg);
		} else {
			System.out.println("Cannot calculate the average");
		}
    }
}
