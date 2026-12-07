package use_case.vote_prediction;

import java.util.Map;

/**
 * The Output Data for the Vote Prediction Use Case.
 */
public class VotePredictionOutputData {
    private final int balance;
    private final String title;
    private final String description;
    private final Map<String, Integer> votesByOption;

    public VotePredictionOutputData(String title, String description, Map<String, Integer> votesByOption) {
        this(title, description, votesByOption, 0);
    }

    public VotePredictionOutputData(String title, String description, Map<String, Integer> votesByOption, int balance) {
        this.balance = balance;
        this.title = title;
        this.description = description;
        this.votesByOption = java.util.Collections.unmodifiableMap(new java.util.LinkedHashMap<>(votesByOption));
    }

    public int getBalance() { return balance; }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, Integer> getVotesByOption() {
        return votesByOption;
    }
}
