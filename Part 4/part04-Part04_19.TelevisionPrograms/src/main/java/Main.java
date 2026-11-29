import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // implement here your program that uses the TelevisionProgram class
        ArrayList<TelevisionProgram> programs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("Name: ");
			String name = scanner.nextLine();
			if (name.isEmpty()) {
				break;
			}
			System.out.println("Duration: ");
			Integer duration = Integer.valueOf(scanner.nextLine());
			int durationInt = duration;
			TelevisionProgram programInfo = new TelevisionProgram(name, durationInt);
			programs.add(programInfo);
		}
		int index = 0;
		System.out.println("Program's maximum duration? ");
		Integer maxduration = Integer.valueOf(scanner.nextLine());
		while (index < programs.size()) {
			if (programs.get(index).getDuration() <= maxduration) {
				System.out.println(programs.get(index).toString());
			}
			index++;
		}
    }
}
