
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
		System.out.println("Where to?");
		Integer top = Integer.valueOf(scanner.nextLine());
		Integer bot;
		System.out.println("Where from?");
		bot = Integer.valueOf(scanner.nextLine());
		if (bot.equals(null)) {
			bot = 0;
		}
		while (bot <= top) {
			System.out.println(bot);
			bot++;
		}
    }
}
