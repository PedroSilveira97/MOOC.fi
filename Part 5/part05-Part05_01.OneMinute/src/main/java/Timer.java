public class Timer {

	private ClockHand seconds;
	private ClockHand hundredOfSeconds;

	public Timer() {
		this.seconds = new ClockHand(60);
		this.hundredOfSeconds = new ClockHand(100);
	}

	public void advance() {
		hundredOfSeconds.advance();
		if (hundredOfSeconds.value() == 0) {
			seconds.advance();
		}
	}

	public String toString() {
		String str;
		str = String.valueOf(seconds) + ":" + String.valueOf(hundredOfSeconds);
		return str;
	}
}
