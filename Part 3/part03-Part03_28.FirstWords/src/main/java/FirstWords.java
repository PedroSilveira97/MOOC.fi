
import java.util.Scanner;

public class FirstWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		while (scanner.hasNextLine()) {
			String str = scanner.nextLine();
			int index = str.indexOf(' ');
			if (index != -1) {
				str = str.substring(0, index);
			}
			System.out.println(str);
		}
    }
}
