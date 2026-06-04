
import java.util.Scanner;

public class DivisibleByThree {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		divisibleByThreeInRange(3,6);
	}
	public static void divisibleByThreeInRange (int start, int end){
		while (true) {
			if (start == end) {
				if (start % 3 == 0) {
					System.out.println(start);
				}
				break;
			} else if (start < end) {
				if (start % 3 == 0) {
					System.out.println(start);
				}
				start++;
			} else if (start > end) {
				if (start % 3 == 0) {
					System.out.println(start);
				}
				start--;
			}
		}
	}
}
