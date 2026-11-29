import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // implement here the program that allows the user to enter
        // book information and to examine them
		Scanner scanner = new Scanner(System.in);
		ArrayList<Book> list = new ArrayList<>();
		while (true) {
			System.out.println("Title: ");
			String title = scanner.nextLine();
			if (title.isEmpty()) {
				break;
			}
			System.out.println("Pages: ");
			String pages = scanner.nextLine();
			System.out.println("Publication year: ");
			String publicationYear = scanner.nextLine();
			Book newEntry = new Book(title, pages, publicationYear);
			list.add(newEntry);
		}
		System.out.println("What informarion will be printed? ");
		String info = scanner.nextLine();
		int index = 0;
		while (index < list.size()) {
			if (info.equals("everything")) {
				System.out.println(list.get(index).everything());
			} else if (info.equals("name")) {
				System.out.println(list.get(index).justName());
			}
			index++;
		}
    }
}
