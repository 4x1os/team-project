package app;

public interface CurrentUser {
    String getUsername();
    void setUsername(String u);
    void logout();
}
