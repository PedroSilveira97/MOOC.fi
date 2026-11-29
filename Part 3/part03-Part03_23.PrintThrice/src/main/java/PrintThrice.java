
import java.util.Scanner;

public class PrintThrice {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
		String str = String.valueOf(scanner.nextLine());
		int count = 3;
		while (count-- > 0) {
			System.out.print(str);
		}
    }
}
