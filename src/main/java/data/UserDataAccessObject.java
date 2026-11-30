package data;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

import use_case.create_prediction.CreatePredictionDataAccessInterface;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import java.io.*;

import use_case.signup.SignupDataAccessInterface;
import entity.User;
/**
 * DAO for user data implemented using a File to persist the data.
 * this firestore genuinely testing my patience bro
 */
public class UserDataAccessObject implements SignupDataAccessInterface {
    
    private final FileInputStream serviceAccount;
    private final FirebaseOptions options;
    private final Firestore database;

    public UserDataAccessObject() throws FileNotFoundException, IOException {
        serviceAccount = new FileInputStream("src/firebasekey.json");
        options = FirebaseOptions.builder()
            .setCredentials(GoogleCredentials.fromStream(this.serviceAccount))
            .build();
        FirebaseApp.initializeApp(options);
        database = FirestoreClient.getFirestore();
    }

    public boolean existsByUsername(String username) {
        if (username == null || username.isBlank()){ throw new IllegalArgumentException("Title cannot be empty");}
        DocumentReference docRef = database.collection("users").document(username);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        try{
            DocumentSnapshot document = future.get();
            return document.exists();
        } catch (Exception e){
            throw new RuntimeException("Database request failed: ", e);
        }
    }
    
    public void save(User user){
        database.collection("username")
            .add(user);
    }
    
}
