
import java.util.ArrayList;
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		ArrayList<String[]> list = new ArrayList<>();
		Integer max = 0;
		Integer index = 0;
		while (scanner.hasNextLine()) {
			String[] array = scanner.nextLine().split(",");
			if (array.length == 2) {
				list.add(array);
			}
			while (index < list.size()) {
				if (Integer.valueOf(list.get(index)[1]) > max) {
					max = Integer.valueOf(list.get(index)[1]);
				}
				index++;
			}
			index = 0;
			while (Integer.valueOf(list.get(index)[1]) != max) {
				index++;
			}
		}
		System.out.println("Name of the oldest: " + list.get(index)[0]);
    }
}
