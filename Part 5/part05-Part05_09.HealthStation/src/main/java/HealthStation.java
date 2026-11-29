
public class HealthStation {
	private int count = 0;

	public void feed(Person person) {
		person.setWeight(person.getWeight() + 1);
	}

	public int weighings() {
		return count;
	}

    public int weigh(Person person) {
        // return the weight of the person passed as the parameter
		count++;
        return person.getWeight();
    }

}
