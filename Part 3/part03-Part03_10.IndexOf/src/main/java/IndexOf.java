
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOf {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                break;
            }

            list.add(input);
        }

        System.out.println("Search for? ");
		Integer value = Integer.valueOf(scanner.nextLine());

        // implement here finding the indices of a number

		Integer index = 0;
		while (index < list.size()) {
			if (list.get(index) == value) {
				System.out.println(list.get(index) + " is at index " + index);
			}
			index++;
		}
    }
}
