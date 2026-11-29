
import java.util.ArrayList;

public class PrintInRange {

	public static void printNumbersInRange(ArrayList<Integer> numbers, int lowerLimit, int upperLimit) {
		Integer index = 0;
		System.out.println("The numbers in the range [" + lowerLimit + ", " + upperLimit + "]");
		while (true) {
			if (index >= numbers.size()) {
				break;
			} else if (numbers.get(index) >= lowerLimit && numbers.get(index) <= upperLimit) {
				System.out.println(numbers.get(index));
			}
			index++;
		}
	}


    public static void main(String[] args) {
        // Try your method here
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(3);
		numbers.add(2);
		numbers.add(6);
		numbers.add(-1);
		numbers.add(5);
		numbers.add(1);
		printNumbersInRange(numbers, 0,5);
	}
}
