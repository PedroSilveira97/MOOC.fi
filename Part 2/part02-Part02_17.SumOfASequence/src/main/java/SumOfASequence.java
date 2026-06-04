
import java.util.Scanner;

public class SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		System.out.println("Last number?");
		Integer n = Integer.valueOf(scanner.nextLine());
		Integer sum = 0;
		Integer i = 0;
		while (i <= n) {
			sum = sum + i;
			i++;
		}
		System.out.println("The sum is " + sum);
	}
}
