public class Container {

	private int value;

	public Container() {
		this.value = 0;
	}

	public Container(int value) {
		this.value = value;
	}

	public int contains() {
		return this.value;
	}

	public void add(int amount) {
		if (this.value + amount < 100 && amount > 0)
			this.value = this.value + amount;
		else if (amount > 0)
			this.value = 100;
	}

	public void remove(int amount) {
		if (this.value - amount > 0 && amount > 0)
			this.value = this.value - amount;
		else if (amount > 0)
			this.value = 0;
	}

	public String toString() {
		return this.value + "/100";
	}

}
