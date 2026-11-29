import java.util.ArrayList;

public class TodoList {

	private ArrayList<String> list;

	public TodoList() {
		this.list = new ArrayList<>();
	}

	public void add(String task) {
		if (!list.contains(task))
			list.add(task);
	}

	public void print() {
		int index = 0;
		while (index < list.size()) {
			int print = index + 1;
			String str = print + ": " + list.get(index);
			System.out.println(str);
			index++;
		}
	}

	public void remove(int number) {
		list.remove(number - 1);
	}

}
