

public class Agent {

    private String firstName;
    private String lastName;

    public Agent(String initFirstName, String initLastName) {
        this.firstName = initFirstName;
        this.lastName = initLastName;
    }

	public String toString() {
		String firstAux;
		firstAux = "My name is ";
		String secondAux;
		secondAux = ", ";
		String thirdAux;
		thirdAux = " ";
		String str;
		str = firstAux.concat(lastName);
		str = str.concat(secondAux);
		str = str.concat(firstName);
		str = str.concat(thirdAux);
		str = str.concat(lastName);
		return str;
	}
}
