
import java.util.ArrayList;
import java.util.Scanner;

public class Items {

    public static void main(String[] args) {
        // implement here your program that uses the class Item

        ArrayList<Item> items = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
		while (true) {
			Item newItem = new Item(scanner.nextLine());
			if (newItem.getName().isEmpty()) {
				break;
			}
			items.add(newItem);
		}
		int index = 0;
		while (index < items.size()) {
			String str = items.get(index).toString();
			System.out.println(str);
			index++;
		}
    }
}
