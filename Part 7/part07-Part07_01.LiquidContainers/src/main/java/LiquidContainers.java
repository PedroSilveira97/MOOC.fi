
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

		int first = 0;
		int second = 0;


        while (true) {
            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");

            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }

			String[] parts = input.split(" ");
			String command = parts[0];
			Integer value;
			if (parts[1].contains("-"))
				value = 0;
			else
				value = Integer.valueOf(parts[1]);

			if (command.equals("add")) {
				if (first + value <= 100)
					first = first + value;
				else
					first = 100;
			} else if (command.equals("move")) {
				if (first - value >= 0) {
					second = second + value;
					first = first - value;
					if (second > 100)
						second = 100;
				} else {
					second = second + first;
					first = 0;
					if (second > 100)
						second = 100;
				}
			} else if (command.equals("remove")) {
				if (second - value >= 0) {
					second = second - value;
					if (second > 100)
						second = 100;
				}
				else
					second = 0;
			} else
				continue;

        }
    }

}
