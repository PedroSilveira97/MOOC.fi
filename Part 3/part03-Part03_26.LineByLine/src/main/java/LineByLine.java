
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		while (true) {
			String str = String.valueOf(scanner.nextLine());
			if (str.equals("")) {
				break;
			}
			String[] array = str.split(" ");
			int index = 0;
			while (index < array.length) {
				System.out.println(array[index]);
				index++;
			}
		}
    }
}
