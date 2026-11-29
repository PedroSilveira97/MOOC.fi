public class Gift {

	private int weight;
	private String name;

	public Gift(String name, int weight) {
		this.weight = weight;
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public int getWeight() {
		return this.weight;
	}

	public String toString() {
		return this.getName() + " (" + String.valueOf(this.getWeight()) + " kg)";
	}

}
