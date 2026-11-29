
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

		Container container1 = new Container();
		Container container2 = new Container();

		System.out.println("First: " + container1.toString());
		System.out.println("Second: " + container2.toString());

        while (true) {
            System.out.print("> ");

            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }

			String[] array = input.split(" ");
			String command = array[0];
			Integer value = Integer.valueOf(array[1]);

			if (command.equals("add")) {
				container1.add(value);
			} else if (command.equals("remove")) {
				container2.remove(value);
			} else if (command.equals("move")) {
				if (container1.contains() >= value) {
					container1.remove(value);
					container2.add(value);
				} else {
					container2.add(container1.contains());
					container1.remove(container1.contains());
				}
			}

			System.out.println("First: " + container1.toString());
			System.out.println("Second: " + container2.toString());

        }
    }

}
