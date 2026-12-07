package entity;

/**vote tracks the position a user creates and the value of the position  */
public class Vote {

    private String predictionTitle;
    private String optionText;

    private final User user; // the user who created the position1
    private int value; // the value of the position, in Tbucks
    private int date; // the date the position was created, for a later extension for time series data, for now skeleton

    public Vote(User user, int value, int date){
        this.user = user;
        this.value = value;
        this.date = date;
    }
    public Vote(User user, int value){
        this.user = user;
        this.value = value;
        this.date = 0; // default date for now
    }
    public Vote(User user, String predictionTitle, String optionText, int quantity) {
        this(user, quantity);
        if (user == null || quantity <= 0) { throw new IllegalArgumentException("A user and positive quantity are required"); }
        this.predictionTitle = predictionTitle;
        this.optionText = optionText;
    }

    public String getPredictionTitle() { return predictionTitle; }
    public String getOptionText() { return optionText; }
    public int getQuantity() { return value; }

    public User getUser() {
        return user;
    }
    public int getValue() {
        return value;
    }
    public int getDate() {
        return date;
    }

}
/**
 * extension of the Vote class for a YesVote and NoVote, to track the position of a user in a prediction option, allows greater flexibility in the future
 * YesVote
 */
class YesVote extends Vote {
    public YesVote(User user, int value, int date){
        super(user, value, date);
    }
    public YesVote(User user, int value){
        super(user, value);
    }
}

class NoVote extends Vote {
    public NoVote(User user, int value, int date){
        super(user, value, date);
    }
    public NoVote(User user, int value){
        super(user, value);
    }
}
