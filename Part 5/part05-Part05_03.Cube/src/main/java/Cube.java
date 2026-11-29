public class Cube {
	private int edgeLenght;
	public Cube (int edgeLenght) {
		this.edgeLenght = edgeLenght;
	}

	public int volume() {
		int volume = this.edgeLenght * this.edgeLenght * this.edgeLenght;
		return volume;
	}

	public String toString() {
		String str;
		str = "The lenght of the edge is " + this.edgeLenght + "and the volume " + this.volume();
		return str;
	}
}
