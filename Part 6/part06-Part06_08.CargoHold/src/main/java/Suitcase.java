import java.util.ArrayList;

public class Suitcase {

	private ArrayList<Item> list;
	private int maximumWeight;

	public Suitcase (int maximumWeight) {
		this.maximumWeight = maximumWeight;
		this.list = new ArrayList<>();
	}

	public void addItem(Item item) {
		if (this.totalWeight() + item.getWeight() <= maximumWeight)
			list.add(item);
	}

	public String toString() {
		int totalWeight = 0;
		int index = 0;
		String str;
		if (this.list.isEmpty())
			str = "no items (0 kg)";
		else {
			while (index < this.list.size()) {
				totalWeight = totalWeight + this.list.get(index).getWeight();
				index++;
			}
			if (index == 1)
				str = index + " item (" + totalWeight + " kg)";
			else
				str = index + " items (" + totalWeight + " kg)";
		}
		return str;
	}

	public void printItems() {
		int index = 0;
		while (index < this.list.size()) {
			System.out.println(this.list.get(index).toString());
			index++;
		}
	}

	public int totalWeight() {
		int index = 0;
		int totalWeight = 0;
		if (this.list.isEmpty())
			return 0;
		while (index < this.list.size()) {
			totalWeight = totalWeight + this.list.get(index).getWeight();
			index++;
		}
		return totalWeight;
	}

	public Item heaviestItem() {
		int index = 0;
		if (this.list.isEmpty())
			return null;
		Item item = this.list.get(index);
		index++;
		if (this.list.isEmpty())
			return null;
		while (index < this.list.size()) {
			if (this.list.get(index).getWeight() > item.getWeight())
				item = this.list.get(index);
			index++;
		}
		return item;
	}


}
