
import java.util.Scanner;

public class SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		System.out.println("First number:");
		Integer first =  Integer.valueOf(scanner.nextLine());
		System.out.println("Second number:");
		Integer second =  Integer.valueOf(scanner.nextLine());
		Integer sum = 0;
		while (first <= second) {
			sum = sum + first;
			first++;
		}
		System.out.println("The sum is " + sum);
    }
}
