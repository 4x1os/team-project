package entity;

public class FriendRequest {
    private final User sender;
    private final User receiver;
    private final String senderNote;
    public FriendRequest(User requester, User requestee, String senderNote) {
        this.sender = requester;
        this.receiver = requestee;
        this.senderNote = senderNote;
    }

    public User getSender() { return this.sender; }

    public User getReceiver() { return this.receiver; }

    public String getSenderNote() { return this.senderNote; }
}