
import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(String element) {
        this.elements.add(element);
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }

	public String toString() {
		String str;
		if (elements.isEmpty())
			str = "The collection " + name + " is empty.";
		else if (elements.size() == 1) {
			str = "The collection " + name + " has " + elements.size() + " element:" + "\n" + elements.get(0);
		}
		else {
			str = "The collection " + name + " has " + elements.size() + " elements:";
			int index = 0;
			while (index < elements.size()) {
				str = str + "\n" + elements.get(index);
				index++;
			}
		}
		return str;
	}

}
