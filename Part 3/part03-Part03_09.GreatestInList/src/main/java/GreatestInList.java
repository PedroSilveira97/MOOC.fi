
import java.util.ArrayList;
import java.util.Scanner;

public class GreatestInList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		Integer index = 0;
		Integer greatest;
        ArrayList<Integer> list = new ArrayList<>();
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                break;
            }

            list.add(input);
        }
		if (list.size() != 0) {
			greatest = list.get(0);
			while (index < list.size()) {
				if (list.get(index) > greatest) {
					greatest = list.get(index);
				}
				index++;
			}
	        System.out.println("The greatest number: " + greatest);
		}

        // implement finding the greatest number in the list here
    }
}
