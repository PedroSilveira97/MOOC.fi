
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		String file = scanner.nextLine();
		try (Scanner fileScanner = new Scanner(Paths.get(file))){
			while (fileScanner.hasNextLine()) {
				String line = fileScanner.nextLine();
				String[] array = line.split(",");
				String name = array[0];
				Integer age = Integer.valueOf(array[1]);
				if (age != 1) {
					System.out.println(name + ", age: " + age + " years");
				} else {
					System.out.println(name + ", age: " + age + " year");
				}
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
    }
}
