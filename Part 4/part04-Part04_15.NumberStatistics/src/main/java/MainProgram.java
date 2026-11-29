
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // you can write test code here
        // however, remove all unnecessary code when doing the final parts of the exercise

        // In order for the tests to work, the objects must be created in the
        // correct order in the main program. First the object that tracks the total
        // sum, secondly the object that tracks the sum of even numbers,
        // and lastly the one that tracks the sum of odd numbers!
		int count;
		double avg;
		int sumEven = 0;
		int sumOdd = 0;
		Statistics statistics = new Statistics();
		Statistics evenStatistics = new Statistics();
		Statistics oddStatistics = new Statistics();
		while (scanner.hasNextLine()) {
			System.out.println("Enter numbers:");
			String input = scanner.nextLine();
			if (input.isEmpty()) {
				continue;
			} else if (Integer.valueOf(input) == -1){
				break;
			}
			statistics.addNumber(Integer.valueOf(input));
			if (Integer.valueOf(input) % 2 == 0) {
				evenStatistics.addNumber(Integer.valueOf(input));;
			} else {
				oddStatistics.addNumber(Integer.valueOf(input));;
			}
			count = statistics.getCount();
		}
		avg = statistics.average();
		System.out.println("Sum: " + statistics.sum());
        System.out.println("Sum of even numbers: " + evenStatistics.sum());
        System.out.println("Sum of odd numbers: " + oddStatistics.sum());
    }
}
