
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

	public String longest() {
		int index = 0;
		String str;
		if (elements.isEmpty())
			return null;
		str = elements.get(index);
		index++;
		while (index < elements.size()) {
			if (elements.get(index).length() > str.length()) {
				str = elements.get(index);
			}
			index++;
		}
		return str;
	}

}
