import java.util.List;

public class GroupChat extends Chat{
    public GroupChat(String groupName, List<User> members) {
        super(groupName, members, null);
    }

    public void sendMessage(User sender, String payload)
    {
        if(getMembers().contains(sender))
        {
            Message message = new Message(payload, sender);
            getMessages().add(message);
        }
        else
        {
            System.out.println("User is not a member of this chat.");
        }
    }

     public void addMember(User user)
     {
         if(!getMembers().contains(user))
         {
             getMembers().add(user);
         }
         else
         {
             System.out.println("User is already a member of this chat.");
         }
     }

     public void removeMember(User user)
     {
         if(getMembers().contains(user))
         {
             getMembers().remove(user);
         }
         else
         {
             System.out.println("User is not a member of this chat.");
         }
     }

}
