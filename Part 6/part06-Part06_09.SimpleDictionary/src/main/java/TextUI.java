import java.util.Scanner;

public class TextUI {

	private Scanner scanner;
	private SimpleDictionary dictionary;

	public TextUI(Scanner scanner, SimpleDictionary dictionary) {
		this.scanner = scanner;
		this.dictionary = dictionary;
	}

	public void start() {
		while (true) {
			String command = scanner.nextLine();
			if (command.equals("end")) {
				System.out.println("Bye bye!");
				break;
			}
			else if (command.equals("add")) {
				System.out.println("Word: ");
				String word = scanner.nextLine();
				System.out.println("Translation: ");
				String translation = scanner.nextLine();
				dictionary.add(word, translation);
			}
			else if (command.equals("search")) {
				System.out.println("To be translated: ");
				String toBeTranslated = scanner.nextLine();
				String translated = dictionary.translate(toBeTranslated);
				String str;
				if (translated == null)
					str = "Word " + toBeTranslated + " was not found";
				else
					str = "Translation: " + translated;
				System.out.println(str);
			} else
				System.out.println("Unknown command");
		}
	}

}
