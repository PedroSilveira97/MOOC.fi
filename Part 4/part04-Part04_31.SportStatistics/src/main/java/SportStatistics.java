
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
		System.out.println("File: ");
        Scanner scan = new Scanner(System.in);
		ArrayList<String[]> list = new ArrayList<>();
		String file = scan.nextLine();
		try (Scanner fileScanner = new Scanner(Paths.get(file))) {
			while (fileScanner.hasNextLine()) {
				String line = fileScanner.nextLine();
				String[] array = line.split(",");
				list.add(array);
			}
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		int index = 0;
		int gamesPlayed = 0;
		int gamesWon = 0;
		int gamesLost = 0;
		System.out.println("Team: ");
		String team = scan.nextLine();
		while (index < list.size()) {
			if (list.get(index)[0].equals(team) || list.get(index)[1].equals(team)) {
				gamesPlayed++;
			}
			index++;
		}
		index = 0;
		while (index < list.size()) {
			if (list.get(index)[0].equals(team) && Integer.valueOf(list.get(index)[2]) > Integer.valueOf(list.get(index)[3])) {
				gamesWon++;
			} else if (list.get(index)[1].equals(team) && Integer.valueOf(list.get(index)[2]) < Integer.valueOf(list.get(index)[3])) {
				gamesWon++;
			}
			index++;
		}
		gamesLost = gamesPlayed - gamesWon;
		System.out.println("Games: " + gamesPlayed);
		System.out.println("Wins: " + gamesWon);
		System.out.println("Losses: " + gamesLost);
    }

}
