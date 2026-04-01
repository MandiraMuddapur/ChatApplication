class Message{
    private String payload;
    private long timestamp;
    private User sender;
    Message(String payload, User sender){
        this.payload = payload;
        this.sender = sender;
        this.timestamp = System.currentTimeMillis();
    }

    public String getPayload()
    {
        return payload;
    }

    public long getTimestamp()
    {
        return timestamp;
    }   

    public User getsender()
    {
        return sender;
    }
}