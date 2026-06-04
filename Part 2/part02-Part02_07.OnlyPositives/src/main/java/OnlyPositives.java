
import java.util.Scanner;

public class OnlyPositives {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("Give a number:");
			Integer n = Integer.valueOf(scanner.nextLine());
			if (n == 0) {
				break;
			} else if (n > 0) {
				System.out.println(n * n);
			} else {
				System.out.println("Unsuitable number");
			}
		}
    }
}
