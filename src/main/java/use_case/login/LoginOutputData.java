package use_case.login;

public class LoginOutputData {
    private final String username;
    private final int tBucks;

    public LoginOutputData(String username, int tBucks) {
        this.username = username;
        this.tBucks = tBucks;}

    public String getUsername() {return username;}
    public int getTBucks() {return tBucks;}
}