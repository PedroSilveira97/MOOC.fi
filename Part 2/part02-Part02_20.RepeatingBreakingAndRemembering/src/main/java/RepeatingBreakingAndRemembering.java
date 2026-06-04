
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {

        // This exercise is worth five exercise points, and it is
        // gradually extended part by part.

        // If you want, you can send this exercise to the server
        // when it's just partially done. In that case the server will complain about
        // the parts you haven't done, but you'll get points for the finished parts.

        Scanner scanner = new Scanner(System.in);
		System.out.println("Give numbers:");
		Integer sum = 0;
		Integer count = 0;
		Double avg = 0.0;
		Integer even = 0;
		Integer odd = 0;
		while (true) {
			Integer inputN = Integer.valueOf(scanner.nextLine());
			if (inputN == -1) {
				break;
			} else {
				sum = sum + inputN;
				count++;
				if (inputN % 2 == 0) {
					even++;
				} else {
					odd++;
				}
			}
		}
		avg = (1.0 * sum) / count;
		System.out.println("Thx! Bye!");
		if (count != 0) {
			System.out.println("Sum: " + sum);
			System.out.println("Numbers: " + count);
			System.out.println("Average: " + avg);
			System.out.println("Even: " + even);
			System.out.println("Odd: " + odd);
		}
    }
}
