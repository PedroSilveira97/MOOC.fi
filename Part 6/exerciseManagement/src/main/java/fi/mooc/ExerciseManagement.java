package fi.mooc;
import java.util.ArrayList;

public class ExerciseManagement {

	private ArrayList<Exercise> exercises;

	public ExerciseManagement() {
		this.exercises = new ArrayList<>();
	}

	public ArrayList<String> exerciseList() {
		ArrayList<String> list = new ArrayList<>();
		int index = 0;
		while (index < exercises.size()) {
			list.add(exercises.get(index).getName());
			index++;
		}
		return list;
	}

	public void add(String exercise) {
		this.exercises.add(new Exercise(exercise));
	}

	public void markAsCompleted(String exercise) {
		int index = 0;
		while (index < exercises.size()) {
			if (exercises.get(index).getName().equals(exercise)) {
				exercises.get(index).setCompleted(true);
			}
			index++;
		}
	}

	public boolean isCompleted(String exercise) {
		int index = 0;
		while (index < exercises.size()) {
			if (exercises.get(index).getName().equals(exercise))
				return exercises.get(index).isCompleted();
			index++;
		}
		return false;
	}

}
