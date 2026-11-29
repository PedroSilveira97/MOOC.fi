public class Bird {

	private String name;
	private String nameInLatin;
	private int obsCount;

	public Bird (String name, String nameInLatin) {
		this.name = name;
		this.nameInLatin = nameInLatin;
		this.obsCount = 0;
	}

	public String toString() {
		return name + " (" + nameInLatin + "): " + obsCount + " observations";
	}

	public String getName() {
		return name;
	}

	public void observe() {
		obsCount++;
	}

}
