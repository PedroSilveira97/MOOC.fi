import java.util.ArrayList;

public class Hold {

	private int maximumWeight;
	private ArrayList<Suitcase> list;

	public Hold(int maximumWeight) {
		this.maximumWeight = maximumWeight;
		this.list = new ArrayList<>();
	}

	public void addSuitcase(Suitcase suitcase) {
		int totalWeight = 0;
		int index = 0;
		while (index < list.size()) {
			totalWeight = totalWeight + list.get(index).totalWeight();
			index++;
		}
		if (totalWeight + suitcase.totalWeight() <= maximumWeight)
			list.add(suitcase);
	}

	public String toString() {
		int index = 0;
		int totalWeight = 0;
		String str;

		while (index < list.size()) {
			totalWeight = totalWeight + this.list.get(index).totalWeight();
			index++;
		}
		if (index == 1)
			str = index + " suitcase (" + totalWeight + " kg)";
		else if (index == 0)
			str = "no suitcases (0 kg)";
		else
			str = index + " suitcases (" + totalWeight + " kg)";
		return str;
	}

	public void printItems() {
		int index = 0;
		while (index < list.size()) {
			list.get(index).printItems();
			index++;
		}
	}

}
