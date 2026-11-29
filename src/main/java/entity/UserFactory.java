package entity;

public class UserFactory {
    public User create(String username, String password, String email) {
        return new User(username, password, email);
    }
}
