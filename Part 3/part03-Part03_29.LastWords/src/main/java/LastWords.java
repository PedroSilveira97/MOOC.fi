
import java.util.Scanner;

public class LastWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		while (scanner.hasNextLine()) {
			String str = scanner.nextLine();
			if (!str.contains(" ")) {
				System.out.println(str);
			} else {
				int index = str.lastIndexOf(" ");
				System.out.println(str.substring(index + 1));
			}
		}
    }
}
