
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalInformationCollection {

    public static void main(String[] args) {
        // implement here your program that uses the PersonalInformation class
		String firstName;
		String lastName;
		String idNumber;
        ArrayList<PersonalInformation> infoCollection = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("First name: ");
			firstName = scanner.nextLine();
			if (firstName.isEmpty()) {
				break;
			}
			System.out.println("Last name: ");
			lastName = scanner.nextLine();
			System.out.println("Identification number: ");
			idNumber = scanner.nextLine();
			PersonalInformation pInfo = new PersonalInformation(firstName, lastName, idNumber);
			infoCollection.add(pInfo);
		}
		int index = 0;
		while (index < infoCollection.size()) {
			System.out.println(infoCollection.get(index).getFirstName() + " " + infoCollection.get(index).getLastName());
			index++;
		}
    }
}
