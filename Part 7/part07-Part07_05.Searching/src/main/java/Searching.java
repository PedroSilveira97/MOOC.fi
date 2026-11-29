
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Searching {

    public static void main(String[] args) {
        // The program below is meant for testing the search algorithms you'll write
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        System.out.println("How many books to create?");
        int numberOfBooks = Integer.valueOf(scanner.nextLine());
        for (int i = 0; i < numberOfBooks; i++) {
            books.add(new Book(i, "name for the book " + i));
        }

        System.out.println("Id of the book to search for?");
        int idToSearchFor = Integer.valueOf(scanner.nextLine());

        System.out.println("");
        System.out.println("Searching with linear search:");
        long start = System.currentTimeMillis();
        int linearSearchId = linearSearch(books, idToSearchFor);
        System.out.println("The search took " + (System.currentTimeMillis() - start) + " milliseconds.");
        if (linearSearchId < 0) {
            System.out.println("Book not found");
        } else {
            System.out.println("Found it! " + books.get(linearSearchId));
        }

        System.out.println("");

        System.out.println("");
        System.out.println("Seaching with binary search:");
        start = System.currentTimeMillis();
        int binarySearchId = binarySearch(books, idToSearchFor);
        System.out.println("The search took " + (System.currentTimeMillis() - start) + " milliseconds.");
        if (binarySearchId < 0) {
            System.out.println("Book not found");
        } else {
            System.out.println("Found it! " + books.get(binarySearchId));
        }

    }

    public static int linearSearch(ArrayList<Book> books, int searchedId) {
		int index = 0;
		if (books.size() > 0) {
			while (index < books.size())
			{
				if (books.get(index).getId() == searchedId)
					return index;
				index++;
			}
		}
        return -1;
    }

    public static int binarySearch(ArrayList<Book> books, long searchedId) {
//		books.sort(Comparator.comparing(Book :: getId));
		ArrayList<Book> newList;
		if (books.size() > 0) {
			int index = books.size() / 2;
			long indexId = books.get(index).getId();
			if (indexId == searchedId)
				return index;
			else if (indexId > searchedId) {
				newList = new ArrayList<>(books.subList(0, index));
				return binarySearch(newList, searchedId);
			} else if (indexId < searchedId) {
				newList = new ArrayList<>(books.subList(index + 1, books.size()));
				int result = binarySearch(newList, searchedId);
				if (result != -1)
					return index + 1 + result;
			}
		}
		return -1;
    }
}

