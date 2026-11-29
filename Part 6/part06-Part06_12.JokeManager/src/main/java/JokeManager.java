import java.util.ArrayList;
import java.util.Random;

public class JokeManager {

	private ArrayList<String> jokes;

	public JokeManager() {
		this.jokes = new ArrayList<>();
	}

	public void addJoke(String joke) {
		if (!joke.isEmpty())
			jokes.add(joke);
	}

	public String drawJoke() {
		if (jokes.isEmpty())
			return "Jokes are in short supply.";
		else {
			Random draw = new Random();
			int index = draw.nextInt(jokes.size());
			return jokes.get(index);
		}
	}

	public void printJokes() {
		int index = 0;
		while (index < jokes.size()) {
			System.out.println(jokes.get(index));
			index++;
		}
	}

}
