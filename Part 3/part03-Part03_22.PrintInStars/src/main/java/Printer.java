
public class Printer {

    public static void main(String[] args) {
        // You can test the method here
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {
        // Write some code in here
		int count;
		int index = 0;
		while (index < array.length) {
			count = array[index];
			while (count != 0) {
				System.out.print("*");
				count--;
			}
			System.out.print("\n");
			index++;
		}
    }

}
