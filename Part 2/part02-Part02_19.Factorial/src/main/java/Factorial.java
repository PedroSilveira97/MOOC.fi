
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		System.out.println("Give a number:");
		Integer n = Integer.valueOf(scanner.nextLine());
		Integer print = 1;
		while (n > 0) {
			print = print * n;
			n--;
		}
		System.out.println("FActorial: " + print);
    }
}
