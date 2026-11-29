import java.util.ArrayList;

public class Stack {

	ArrayList<String> list = new ArrayList<>();

	public boolean isEmpty() {
		if (list.isEmpty())
			return true;
		return false;
	}

	public void add(String value) {
		list.add(value);
	}

	public ArrayList<String> values() {
		return list;
	}

	public String take() {
		int index = list.size() - 1;
		String str = String.valueOf(list.get(index));
		list.remove(index);
		return str;
	}
}
