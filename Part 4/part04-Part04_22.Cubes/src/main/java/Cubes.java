
import java.util.Scanner;

public class Cubes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer number;
		String str;
		while (true) {
			str = scanner.nextLine();
			if (str.equals("end")) {
				break;
			} else {
				number = Integer.valueOf(str);
				System.out.println(number * number * number);
			}
		}
    }
}
