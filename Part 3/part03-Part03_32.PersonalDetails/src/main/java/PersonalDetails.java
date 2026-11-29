
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		ArrayList<String[]> list = new ArrayList();
		Integer index = 0;
		Integer count = 0;
		Integer sum = 0;
		Double avg;
		while (scanner.hasNextLine()) {
			String[] array = scanner.nextLine().split(",");
			if (array.length == 2) {
				list.add(array);
			} else {
				continue;
			}
		}
		String name = list.get(0)[0];
		if (list.size() == 1) {
			avg = 1.0 * Integer.valueOf(list.get(0)[1]);
		} else {
			while (index < list.size()) {
				if (name.length() < list.get(index)[0].length()) {
					name = list.get(index)[0];
				}
				sum = sum + Integer.valueOf(list.get(index)[1]);
				count++;
				index++;
			}
			avg = (1.0) * sum / count;
		}
		System.out.println("Longest name: " + name);
		System.out.println("Average of birth years: " + avg);
    }
}
