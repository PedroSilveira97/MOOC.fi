
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		System.out.println("Enter points totas, -1 stops: ");
        // Write your program here -- consider breaking the program into
        // multiple classes.
		int count = 0;
		int countPassing = 0;
		double avg;
		int totalGrades = 0;
		int totalPassing = 0;
		String zeroStars = "";
		String oneStar = "";
		String twoStars = "";
		String threeStars = "";
		String fourStars = "";
		String fiveStars = "";
		while (true) {
			Integer grade = Integer.valueOf(scanner.nextLine());
			if (grade == -1)
				break;
			else if (grade >= 0 && grade <= 100) {
				if (grade >= 50) {
						totalPassing = totalPassing + grade;
						countPassing++;
						if (grade < 60)
							oneStar = oneStar + "*";
						else if (grade >= 60 && grade < 70)
							twoStars = twoStars + "*";
						else if (grade >= 70 && grade < 80)
							threeStars = threeStars + "*";
						else if (grade >= 80 && grade < 90)
							fourStars = fourStars + "*";
						else
							fiveStars = fiveStars + "*";
					}
				else if (grade < 50) {
					zeroStars = zeroStars + "*";
				}
				count++;
				totalGrades = totalGrades + grade;
			}
		}
		avg = 1.0 * totalGrades / count;
		System.out.println("Point average (all): " + avg);
		avg = 1.0 * totalPassing / countPassing;
		System.out.println("Point average (passing): " + avg);
		avg = 1.0 * 100 * countPassing / count;
		System.out.println("Pass percentage: " + avg);
		System.out.println("Grades distribution: ");
		System.out.println("5: " + fiveStars);
		System.out.println("4: " + fourStars);
		System.out.println("3: " + threeStars);
		System.out.println("2: " + twoStars);
		System.out.println("1: " + oneStar);
		System.out.println("0: " + zeroStars);
    }
}
