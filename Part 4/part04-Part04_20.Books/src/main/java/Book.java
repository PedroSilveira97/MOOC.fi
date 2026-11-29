public class Book {
	private String name;
	private String pages;
	private String year;

	public Book(String bName, String bPages, String bYear) {
		this.name = bName;
		this.pages = bPages;
		this.year = bYear;
	}

	public String justName() {
		return this.name;
	}

	public String everything() {
		return this.name + ", " + this.pages + " pages, " + this.year;
	}
}
