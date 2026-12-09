package entity;

import java.util.ArrayList;

// Entity User represents a user account
public class User {
    private final String username;
    private final String password;
    private final String email;

    private boolean admin = false; //TODO: implement admin functionality
    private int tBucks = 500;
    private int totalPredictions = 0;
    private int successfulPredictions = 0;
    private final ArrayList<Vote> votes = new ArrayList<>();

    public User(String username, String password, String email) {
        this(username, password, email, false);
    }

    public User(String username, String password, String email, boolean admin) {
        if (username == null || username.isEmpty()){
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (password == null || password.isEmpty()){
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        if (email == null || email.isEmpty()){
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        // If ALL arguments are valid so-far, initialize user account
        this.username = username;
        this.password = password;
        this.email = email;
        this.admin = admin;
    }

    public String getUsername() {return username;}
    public String getPassword() {return password;}
    public String getEmail() {return email;}
    public boolean isAdmin() {return admin;}
    public int getTBucks() {return tBucks;}
    public void setTBucks(int tBucks) {
        if (tBucks < 0) { throw new IllegalArgumentException("Balance cannot be negative"); }
        this.tBucks = tBucks;
    }
    public int getTotalPredictions() {return totalPredictions;}
    public int getSuccessfulPredictions() {return successfulPredictions;}
    public ArrayList<Vote> getVotes() {return votes;}

    public void AddTbucks(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to add cannot be negative");
        }
        this.tBucks += amount;
    }
    public void SubtractTbucks(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to subtract cannot be negative");
        }
        if (this.tBucks - amount < 0) {
            throw new IllegalArgumentException("Insufficient T-bucks");
        }
        this.tBucks -= amount;
    }

    public void incrementTotalPredictions() {
        this.totalPredictions++;
    }
    public void incrementSuccessfulPredictions() {
        this.successfulPredictions++;
    }
    public void addVote(Vote vote) {
        if (vote == null) {
            throw new IllegalArgumentException("Vote cannot be null");
        }
        this.votes.add(vote);
    }

}
