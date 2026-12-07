package entity;
import java.util.List;
/**
 * Entity of a prediction. Predictions hold a list of predictionoptions which track user votes.
 */
public class Prediction {

    private final String title;
    private final String description;
    private final String author;
    private final List<PredictionOption> options;

    /**
     * Creates a new user with the given non-empty name and non-empty password.
     * @param title the title of the prediction
     * @param description the description of the prediction
     * @param options the list of selectable predictions
     * @throws IllegalArgumentException if the password or name are empty
     */
    public Prediction(String title, String description, List<PredictionOption> options, String author) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        if (options == null || options.size() < 2){
            throw new IllegalArgumentException("Must have at least 2 predictions");
        }

        this.title = title;
        this.description = description;
        java.util.Set<String> labels = new java.util.HashSet<>();
        for (PredictionOption option : options) {
            if (option == null || !labels.add(option.getText())) { throw new IllegalArgumentException("Options must be distinct"); }
        }
        this.options = List.copyOf(options);
        this.author = author;
    }

    public Vote purchaseVotes(User user, String optionText, int quantity) {
        if (user == null || quantity <= 0) { throw new IllegalArgumentException("A user and positive quantity are required"); }
        PredictionOption selected = null;
        for (PredictionOption option : options) {
            if (option.getText().equals(optionText)) { selected = option; }
            else if (option.hasVoted(user.getUsername())) { throw new IllegalArgumentException("You already voted for another option"); }
        }
        if (selected == null) { throw new IllegalArgumentException("Option does not exist"); }
        if (user.getTBucks() < quantity) { throw new IllegalArgumentException("Insufficient tBucks"); }
        Math.addExact(selected.getVoteCount(), quantity);
        Vote vote = new Vote(user, title, optionText, quantity);
        selected.addVotes(user.getUsername(), quantity);
        user.SubtractTbucks(quantity);
        user.addVote(vote);
        return vote;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
    public List<PredictionOption> getOptions(){
        return options;
    }
    public String getAuthor(){return author;}
}
