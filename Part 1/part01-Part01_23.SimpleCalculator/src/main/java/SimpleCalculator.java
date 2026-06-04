
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
		System.out.println("Give the first number:");
		Integer first = Integer.valueOf(scanner.nextLine());
		System.out.println("Give the second number:");
		Integer second = Integer.valueOf(scanner.nextLine());
		Integer sum = first + second;
		Integer subtraction = first - second;
		Integer multiply = first * second;
		Double division = ((1.0 * first) / second);
		System.out.println(first + " + " + second + " = " + sum);
		System.out.println(first + " - " + second + " = " + subtraction);
		System.out.println(first + " * " + second + " = " + multiply);
		System.out.println(first + " / " + second + " = " + division);
    }
}
