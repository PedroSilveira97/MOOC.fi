
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		while (scanner.hasNextLine()) {
			String[] array;
			String str = String.valueOf(scanner.nextLine());
			int index = 0;
			array = str.split(" ");
			while (index < array.length) {
				if (array[index].contains("av")) {
					System.out.println(array[index]);
				}
				index++;
			}
		}
    }
}
