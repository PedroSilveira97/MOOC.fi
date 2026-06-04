
import java.util.Scanner;

public class DoubleInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // write your program here
	System.out.println("Give a number:");
	String str = scanner.nextLine();
	Double n = Double.valueOf(str);
	System.out.println("You gave the number " + n);
    }
}
