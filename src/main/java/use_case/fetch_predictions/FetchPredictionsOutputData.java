package use_case.fetch_predictions;


import java.util.List;
import java.util.Set;

public class FetchPredictionsOutputData {

    private final List<String> titles;
    private final List<String> descriptions;
    private final List<List<String>> optionTitles;
    private final List<List<Set>> optionVotes;
    private final List<List<Integer>> optionVoteCounts;
    private final List<String> authors;

    public FetchPredictionsOutputData(List<String> titles, List<String> descriptions, List<List<String>> optionTitles, List<List<Set>> optionVotes, List<List<Integer>> optionVoteCounts, List<String> authors){
        this.titles = titles;
        this.descriptions = descriptions;
        this.optionTitles = optionTitles;
        this.optionVotes = optionVotes;
        this.optionVoteCounts = optionVoteCounts;
        this.authors = authors;
    }

    public List<String> getTitles() { return this.titles; }

    public List<String> getDescriptions() { return this.descriptions; }

    public List<List<String>> getOptionTitles() { return this.optionTitles; }

    public List<List<Set>> getOptionVotes() { return this.optionVotes; }

    public List<List<Integer>> getOptionVoteCounts() { return this.optionVoteCounts; }

    public List<String> getAuthors() { return this.authors; }
}
