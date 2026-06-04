
public class AdvancedAstrology {

    public static void printStars(int number) {
		while (number > 0) {
			System.out.print("*");
			number--;
		}
		System.out.println("");
	}

    public static void printSpaces(int number) {
		while (number > 0) {
			System.out.print(" ");
			number--;
		}
	}

    public static void printTriangle(int size) {
		Integer line = 1;
		while (line <= size) {
			printSpaces(size - line);
			printStars(line);
			line++;
		}
	}

    public static void christmasTree(int height) {
		Integer line = 1;
		Integer stars = 1;
		while (line <= height) {
			printSpaces(height - line);
			printStars(stars);
			stars = stars + 2;
			line++;
		}
		printSpaces(height - 2);
		printStars(3);
		printSpaces(height - 2);
		printStars(3);
	}

    public static void main(String[] args) {
        // The tests are not checking the main, so you can modify it freely.

        printTriangle(5);
        System.out.println("---");
        christmasTree(4);
        System.out.println("---");
        christmasTree(10);
    }
}
