
import java.util.ArrayList;

public class Menu {

    private ArrayList<String> meals;

    public Menu() {
        this.meals = new ArrayList<>();
    }


    // implement the required methods here

	public void addMeal(String meal) {
		if (!meals.contains(meal))
			this.meals.add(meal);
	}

	public void printMeals() {
		int index = 0;
		while (index < meals.size()) {
			System.out.println(meals.get(index));
			index++;
		}
	}

	public void clearMenu() {
		this.meals.clear();
	}

}
