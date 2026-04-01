import java.util.ArrayList;
import java.util.List;



public class OnetoOneChat extends Chat {
    public OnetoOneChat(User user1, User user2) {
        super(user1.getId() + "_" + user2.getId(), List.of(user1, user2), new ArrayList<>());
    }

    public void sendMessage(User sender, String payload) {
        if (getMembers().contains(sender)) {
            Message message = new Message(payload, sender);
            getMessages().add(message);
        } else {
            System.out.println("User is not a member of this chat.");
        }
    }
}