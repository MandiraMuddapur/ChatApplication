import java.util.UUID;

class User{
    private String name;
    private String id;
    public User(String name){
        this.name = name;
        this.id = UUID.randomUUID().toString();
    }

    public String getName()
    {
        return name;
    }

    public String getId()
    {
        return id;
    }
}