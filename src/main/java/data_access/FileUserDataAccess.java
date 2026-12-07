package data_access;

import entity.User;
import entity.UserFactory;
import use_case.signup.SignupDataAccessInterface;
import use_case.login.LoginUserDataInterface;


import java.io.*; // FileReader, IOException

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Used for testing only. Should not be used in production.
 */
public class FileUserDataAccess implements SignupDataAccessInterface,
        LoginUserDataInterface {

    private static final String HEADER = "username,password,email,admin";

    private final File csvFile; // Stores reference point to temp_data_access_TAM

    // Creates a dictionary that associates column names with column indices
    private final Map<String, Integer> headers = new LinkedHashMap<>();

    // Creates a dictionary that associates with String username to User object
    private final Map<String, User> accounts = new HashMap<>();

    private String currentUsername;

    public FileUserDataAccess(String csvPath, UserFactory userFactory) {
        // Creates reference to CSV file
        csvFile = new File(csvPath);

        headers.put("username", 0);
        headers.put("password", 1);
        headers.put("email", 2);
        headers.put("admin", 3);

        // Create the file (with just a header) if it doesn't exist yet
        if (!csvFile.exists()) {
            save();
        }

        // Opens the CSV file
        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            reader.readLine(); // Skip the header (username,password,email

            String row;

            while ((row = reader.readLine()) != null) {
                final String[] col = row.split(",");

                final String username = col[headers.get("username")];
                final String password = col[headers.get("password")];
                final String email = col[headers.get("email")];
                final boolean admin = Boolean.parseBoolean(col[headers.get("admin")]);

                final User user = userFactory.createUser(username, password, email, admin);
                accounts.put(username, user);
            }
        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public boolean usernameExists(String username) {
        return accounts.containsKey(username);
    }

    @Override
    public User getUser(String username) {
        return accounts.get(username);
    }

    @Override
    public void setCurrentUsername(String username) {
        this.currentUsername = username;
    }

    public String getCurrentUsername(){ return currentUsername; }

    @Override
    public void save(User user) {
        accounts.put(user.getUsername(), user);
        this.save();
    }

    @Override
    public boolean emailExists(String email) {
        for (User user : accounts.values()) {
            if (user.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    private void save() {
        // Overwrites the existing CSV file contents
        final File parent = csvFile.getAbsoluteFile().getParentFile();
        if (parent != null) {
            parent.mkdirs();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
            writer.write(HEADER);
            writer.newLine();

            for (User user : accounts.values()) {
                final String line = String.format("%s,%s,%s,%s",
                        user.getUsername(),
                        user.getPassword(),
                        user.getEmail(),
                        user.isAdmin());

                writer.write(line);
                writer.newLine();
            }
        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}