import java.util.ArrayList;

public class Room {
	ArrayList<Person> list = new ArrayList<>();
	public void add(Person person) {
		list.add(person);
	}

	public boolean isEmpty() {
		if (list.isEmpty()) {
			return true;
		}
		return false;
	}

	public ArrayList<Person> getPersons() {
		return list;
	}

	public Person shortest() {
		if (list.isEmpty())
			return null;
		int index = 0;
		Person start = list.get(index);
		index++;
		while (index < list.size()) {
			if (list.get(index).getHeight() < start.getHeight()) {
				start = list.get(index);
			}
			index++;
		}
		return start;
	}

	public Person take() {
		if (list.isEmpty())
			return null;
		Person returnPerson = shortest();
		list.remove(shortest());
		return returnPerson;
	}

}
