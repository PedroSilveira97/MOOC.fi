
public class StarSign {

    public static void main(String[] args) {


        //The tests are not checking the main, so you can modify it freely.
        //NB: If the tests don't seem to pass, you should try the methods here
        //in the main to make sure they print the correct shapes!

        printStars(3);
        System.out.println("\n---");  // printing --- between the shapes
        printSquare(4);
        System.out.println("\n---");
        printRectangle(5, 6);
        System.out.println("\n---");
        printTriangle(3);
        System.out.println("\n---");
    }

    public static void printStars(int number) {
		while (number > 0) {
			System.out.print("*");
			number--;
		}
		System.out.print("\n");
    }

    public static void printSquare(int size) {
		Integer line = 0;
		Integer row;
		while (line < size) {
			row = 0;
			while (row < size) {
				System.out.print("*");
				row++;
			}
			System.out.print("\n");
			line++;
		}
    }

    public static void printRectangle(int width, int height) {
		Integer rectangleWidth;
		Integer rectangleHeight = height;
		while (rectangleHeight > 0) {
			rectangleWidth = width;
			while (rectangleWidth > 0) {
				System.out.print("*");
				rectangleWidth--;
			}
			System.out.print("\n");
			rectangleHeight--;
		}
    }

    public static void printTriangle(int size) {
		Integer height = 0;
		Integer stars;
		while (height < size) {
			stars = height + 1;
			while (stars > 0) {
				System.out.print("*");
				stars--;
			}
			System.out.print("\n");
			height++;
		}
    }
}
