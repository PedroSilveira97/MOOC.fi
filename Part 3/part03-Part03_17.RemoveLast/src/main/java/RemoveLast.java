
import java.util.ArrayList;

public class RemoveLast {
	public static void removeLast(ArrayList<String> strings) {
		Integer index = 0;
		while (true) {
			if (index == strings.size()) {
				break;
			}
			index++;
		}
		if (strings.isEmpty() == false) {
			strings.remove(index - 1);
		}
	}
    public static void main(String[] args) {
        // Try your method in here
		ArrayList<String> strings = new ArrayList<>();

		strings.add("First");
		strings.add("Second");
		strings.add("Third");

		System.out.println(strings);
		removeLast(strings);
		System.out.println(strings);
	}

}
