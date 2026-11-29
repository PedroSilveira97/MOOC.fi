
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		String str = scanner.nextLine();
		str = str.substring(str.indexOf(",") + 1);
		Integer max = Integer.parseInt(str);
		while (scanner.hasNextLine()) {
			str = scanner.nextLine();
			if (str.isEmpty()) {
				continue;
			} else {
				str = str.substring(str.indexOf(",") + 1);
				Integer n = Integer.valueOf(str);
				if (n > max) {
					max = n;
				}
			}
		}
		System.out.println("Age of the oldest: " + max);
    }
}
