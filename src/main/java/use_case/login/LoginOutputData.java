package use_case.login;

public class LoginOutputData {
    private final String username;
    private final boolean isAdmin;

    public LoginOutputData(String username, boolean isAdmin) {this.username = username; this.isAdmin = isAdmin;}

    public String getUsername() {return username;}

    public boolean getIsAdmin() { return isAdmin;}
}