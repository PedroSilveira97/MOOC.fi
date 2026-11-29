
import java.util.Scanner;
import java.util.ArrayList;

public class mainProgram {

    public static void main(String[] args) {
        // NB! Do not create other scanner objects than the one below
        // if and when you create other classes, pass the scanner to them
        // as a parameter

        Scanner scan = new Scanner(System.in);

		ArrayList<Bird> birds = new ArrayList<>();

		while (true) {
			System.out.println("?");
			String command = scan.nextLine();
			if (command.equals("Quit"))
				break;
			else if (command.equals("Add")) {
				System.out.println("Name: ");
				String name = scan.nextLine();
				System.out.println("Name in Latin: ");
				String nameInLatin = scan.nextLine();
				birds.add(new Bird(name, nameInLatin));
			}
			else if (command.equals("All")) {
				if (!birds.isEmpty()) {
					int index = 0;
					while (index < birds.size()) {
						System.out.println(birds.get(index).toString());
						index++;
					}
				} else
					continue;
			} else if (command.equals("One")) {
				System.out.println("Bird?");
				String bird = scan.nextLine();
				int index = 0;
				boolean found = false;
				if (!birds.isEmpty()) {
					while (index < birds.size()) {
						if (birds.get(index).getName().equals(bird)) {
							System.out.println(birds.get(index).toString());
							found = true;
							break;
						}
						index++;
					}
				} else
					continue;
				if (found == false)
					System.out.println("Not a bird!");
			} else if (command.equals("Observation")) {
				System.out.println("Bird?");
				String bird = scan.nextLine();
				int index = 0;
				boolean found = false;
				if (!birds.isEmpty()) {
					while (index < birds.size()) {
						if (birds.get(index).getName().equals(bird)) {
							birds.get(index).observe();
							found = true;
							break;
						}
						index++;
					}
					if (found == false)
						System.out.println("Not a bird!");
				} else
					continue;
			}
		}
    }

}
