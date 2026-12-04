package data;
import app.CurrentUser;

public class CurrentUserDataAccess implements CurrentUser {
    private String username;

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public void setUsername(String u) {
        this.username = u;
    }

    @Override
    public void logout() {
        this.username = null;
    }
}
