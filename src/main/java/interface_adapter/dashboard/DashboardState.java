package interface_adapter.dashboard;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DashboardState {
    private String username = "";
    private int tBucks;
    private boolean isAdmin = false;

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public int getTBucks() { return tBucks;}

    public void setTBucks(int tBucks) { this.tBucks = tBucks;}
    public boolean getIsAdmin() { return isAdmin; }

    public void setIsAdmin(boolean isAdmin) { this.isAdmin = isAdmin; }

    private String fetchError = "";

    private List<String> titles = new ArrayList<>();

    private List<String> descriptions = new ArrayList<>();

    private List<List<String>> optionTitles = new ArrayList<>();

    private List<List<Set>> optionVotes = new ArrayList<>();

    private List<List<Integer>> optionVoteCounts = new ArrayList<>();

    private List<String> authors = new ArrayList<>();

    public List<String> getTitles() { return this.titles; }

    public void setTitles(List<String> titles) { this.titles = titles; }

    public List<String> getDescriptions() { return this. descriptions; }

    public void setDescriptions(List<String> descriptions) { this.descriptions = descriptions; }

    public List<List<String>> getOptionTitles() { return this.optionTitles; }

    public void setOptionTitles(List<List<String>> optionTitles) { this.optionTitles = optionTitles; }

    public List<List<Set>> getOptionVotes() { return this.optionVotes; }

    public void setOptionVotes(List<List<Set>> optionVotes) { this.optionVotes = optionVotes; }

    public List<String> getAuthors() { return this.authors; }

    public void setAuthors(List<String> authors) { this.authors = authors; }

    public String getFetchError() { return this.fetchError; }

    public void setFetchError(String error) { this.fetchError = error; }

    public List<List<Integer>> getOptionVoteCounts() {
        return optionVoteCounts;
    }

    public void setOptionVoteCounts(List<List<Integer>> optionVoteCounts) {
        this.optionVoteCounts = optionVoteCounts;
    }
}
