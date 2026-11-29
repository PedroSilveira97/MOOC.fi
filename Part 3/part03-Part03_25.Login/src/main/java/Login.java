
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		System.out.println("Enter username:");
		String username = String.valueOf(scanner.nextLine());
		System.out.println("Enter password:");
		String password = String.valueOf(scanner.nextLine());
		String[] array1 = {"alex", "emma"};
		String[] array2 = {"sunshine", "haskell"};
		ArrayList<String[]> list = new ArrayList<>();
		list.add(array1);
		list.add(array2);
		int j = 0;
		boolean status = false;
		while (j < array1.length) {
			if (list.get(0)[j].equals(username) && list.get(1)[j].equals(password)) {
				System.out.println("You have successfully logged in!");
				status = true;
				break;
			}
			j++;
		}
		if (status == false) {
			System.out.println("Incorrect username or password!");
		}
    }
}
