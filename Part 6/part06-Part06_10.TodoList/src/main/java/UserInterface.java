import java.util.Scanner;

public class UserInterface {

	private TodoList toDoList;
	private Scanner scanner;

	public UserInterface(TodoList toDoList, Scanner scanner) {
		this.toDoList = toDoList;
		this.scanner = scanner;
	}

	public void start() {
		while (true) {
			System.out.println("Command: ");
			String command = scanner.nextLine();
			if (command.equals("stop")) {
				break;
			} else if (command.equals("add")) {
				System.out.println("To add: ");
				toDoList.add(scanner.nextLine());
			} else if (command.equals("list")) {
				toDoList.print();
			}
			else if (command.equals("remove")) {
				System.out.println("Which one is removed? ");
				Integer n = Integer.valueOf(scanner.nextLine());
				toDoList.remove(n);
			}
		}
	}

}
