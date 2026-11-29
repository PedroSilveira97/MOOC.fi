import java.util.ArrayList;

public class MessagingService {

	private ArrayList<Message> list;

	public MessagingService() {
		this.list = new ArrayList<>();
	}

	public MessagingService(ArrayList<Message> list) {
		this.list = list;
	}

	public void add(Message message) {
		if (message.getContent().length() <= 280) {
			list.add(message);
		}
	}

	public ArrayList<Message> getMessages() {
		return list;
	}
}
