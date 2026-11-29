import java.util.ArrayList;

public class Package {

	private ArrayList<Gift> list;

	public Package() {
		this.list = new ArrayList<>();
	}

	public Package(ArrayList<Gift> gifts) {
		this.list = gifts;
	}

	public void addGift(Gift gift) {
		list.add(gift);
	}

	public int totalWeight() {
		int index = 0;
		int weight = 0;
		while (index < list.size()) {
			weight = weight + list.get(index).getWeight();
			index++;
		}
		return weight;
	}

}
