import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ChatService {

    HashMap<String, User> users;
    HashMap<String,Chat> chats;
    ChatService(){
        users = new HashMap<>();
        chats = new HashMap<>();
    }

    public User createUser(String name)
    {

        User user = new User(name);
        users.put(user.getId(), user);
        return user;
    }

    public Chat createOneToOneChat(String userId1, String userId2) {
        User u1 = users.get(userId1);
        User u2 = users.get(userId2);
        if (u1 == null || u2 == null) {
            System.out.println("One or both users not found.");
            return null;
        }
        Chat chat = new OnetoOneChat(u1,u2);
        chats.put(chat.getId(), chat);
        return chat;
    }

    public Chat createGroupChat(String groupName, List<String> memberIds) {
        List<User> members = new ArrayList<>();

        for (String id : memberIds) {
            members.add(users.get(id));
        }

        Chat chat = new GroupChat(groupName, members);
        chats.put(chat.getId(), chat);
        return chat;
    }

    
    
}
