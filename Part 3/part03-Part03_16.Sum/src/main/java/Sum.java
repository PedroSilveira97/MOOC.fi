
import java.util.ArrayList;

public class Sum {

	public static int sum(ArrayList<Integer> numbers) {
		int index = 0;
		int sum = 0;
		while (true) {
			if (index == numbers.size()) {
				break;
			} else {
				sum = sum + numbers.get(index);
			}
			index++;
		}
		return sum;
	}
    public static void main(String[] args) {
        // Try your method here
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(3);
		numbers.add(2);
		numbers.add(6);
		numbers.add(-1);
		System.out.println(sum(numbers));
	}

}
