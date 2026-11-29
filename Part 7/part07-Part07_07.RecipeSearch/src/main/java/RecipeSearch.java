
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeSearch {


    public static void main(String[] args) {
		ArrayList<String[]> recipe = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
		System.out.println("File to read: ");
		System.out.print("Commands:\n" +
		"list - lists the recipes\n" +
		"stop - stops the program\n" +
		"find name - searches recipes by name\n" +
		"find cooking time - searches recipes by cooking time\n" +
		"find ingredient - searches recipes by ingredient");
		try {
			File file = new File(scanner.nextLine());
			Scanner fileReader = new Scanner(file);
			ArrayList<String> chunkBuffer = new ArrayList<>();
			while (fileReader.hasNextLine()) {
				String line = fileReader.nextLine();
				if (line.isEmpty()) {
					if (!chunkBuffer.isEmpty()) {
						String[] recipeArray = new String[chunkBuffer.size()];
						int lineCounter = 0;
						while (lineCounter < chunkBuffer.size()) {
							recipeArray[lineCounter] = chunkBuffer.get(lineCounter);
							lineCounter++;
						}
						recipe.add(recipeArray);
						chunkBuffer.clear();
					}
				} else {
					chunkBuffer.add(line);
				}
			}
			if (!chunkBuffer.isEmpty()) {
				String[] recipeArray = new String[chunkBuffer.size()];
				int index = 0;
				while (index < chunkBuffer.size()) {
					recipeArray[index] = chunkBuffer.get(index);
					index++;
				}
				recipe.add(recipeArray);
			}
			fileReader.close();
		} catch (Exception e) {
			System.out.println("File not found.");
		}
		while (true) {
			int recipeIndex = 0;
			String command = scanner.nextLine();
			if (command.equals("stop"))
				break;
			else {
				if (command.equals("list")) {
					while (recipeIndex < recipe.size()) {
						System.out.println(recipe.get(recipeIndex)[0] + ", cooking time: " + recipe.get(recipeIndex)[1]);
						recipeIndex++;
					}
				} else if (command.equals("find name")) {
					System.out.println("Searched word: ");
					String aux = scanner.nextLine();
					while (recipeIndex < recipe.size()) {
						if (recipe.get(recipeIndex)[0].contains(aux)) {
							System.out.println(recipe.get(recipeIndex)[0] + ", cooking time: " + recipe.get(recipeIndex)[1]);
						}
						recipeIndex++;
					}
				} else if (command.equals("find cooking time")) {
					System.out.println("Max cooking time");
					String aux = scanner.nextLine();
					while (recipeIndex < recipe.size()) {
						if (Integer.valueOf(aux) >= Integer.valueOf(recipe.get(recipeIndex)[1])) {
							System.out.println(recipe.get(recipeIndex)[0] + ", cooking time: " + recipe.get(recipeIndex)[1]);
						}
						recipeIndex++;
					}
				} else if (command.equals("find ingredient")) {
					System.out.println("Ingredient: ");
					String ingredient = scanner.nextLine();

					while (recipeIndex < recipe.size()) {
						String[] currentRecipe = recipe.get(recipeIndex);
						int ingredientIndex = 2;
						boolean found = false;
						while (ingredientIndex < currentRecipe.length) {
							if (currentRecipe[ingredientIndex].equals(ingredient)) {
								found = true;
								break;
							}
							ingredientIndex++;
						}
						if (found)
							System.out.println(recipe.get(recipeIndex)[0] + ", cooking time: " + recipe.get(recipeIndex)[1]);
						recipeIndex++;
					}
				}
			}

		}
    }

}
