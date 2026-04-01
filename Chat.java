import java.util.ArrayList;
import java.util.List;
public abstract class Chat {
    private String id;
    private List<Message> messages;
    private List<User> members;

    Chat(String id, List<User> members,List<Message> messages){
        this.id = id;
        this.members = new ArrayList<>();
        this.messages= new ArrayList<>();
    }

    public String getId()
    {
        return id;
    }

    public List<Message> getMessages()
    {
        return messages;
    }
    public List<User> getMembers()
    {
        return members;
    }   
     
    
}
