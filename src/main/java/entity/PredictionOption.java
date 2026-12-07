package entity;

import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.Set;

/**
 * A single choice within a Prediction, tracking which users voted for it.
 * Each user can buy either a "yes" or "no" vote for a given option, but not both.
 * Each user can buy multiple shares using Tbucks as collateral, adding their tbucks to the total pool of Tbucks for that option.
 * eventually, we can create a volume mechanism showing number of trades made in each individual option, and the total number of trades made in the entire prediction.
 * 
 */
public class PredictionOption {
    private final String text;
    private final Map<String, Integer> votes = new HashMap<>();

    /**
     * Creates a new option with the given non-empty text.
     * @param text the option text
     * @throws IllegalArgumentException if text is null or blank
     */
    public PredictionOption(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Option text cannot be empty");
        }
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public int getVoteCount() {
        return votes.values().stream().reduce(0, Math::addExact);
    }

    public Set<String> getVoterIds() { return Collections.unmodifiableSet(votes.keySet()); }
    public Map<String, Integer> getVotes() { return Collections.unmodifiableMap(votes); }
    public int getQuantity(String userId) { return votes.getOrDefault(userId, 0); }

    public void addVotes(String userId, int quantity) {
        if (userId == null || userId.isBlank() || quantity <= 0) { throw new IllegalArgumentException("Invalid vote quantity or user"); }
        Math.addExact(getVoteCount(), quantity);
        votes.put(userId, Math.addExact(getQuantity(userId), quantity));
    }

    /**
     * @return true if the vote was recorded, false if this user already voted for this option
     */
    public boolean addVote(String userId) {
        if (hasVoted(userId)) { return false; }
        addVotes(userId, 1);
        return true;
    }

    public void removeVote(String userId) {
        votes.remove(userId);
    }

    public boolean hasVoted(String userId) {
        return votes.containsKey(userId);
    }
}
