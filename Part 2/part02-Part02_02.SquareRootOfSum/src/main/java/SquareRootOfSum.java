
import java.util.Scanner;

public class SquareRootOfSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer first = Integer.valueOf(scanner.nextLine());
		Integer second = Integer.valueOf(scanner.nextLine());
		Double sum = Math.sqrt(Double.valueOf(first + second));
		System.out.println(sum);
    }
}
