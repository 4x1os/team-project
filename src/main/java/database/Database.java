package database;

import java.io.FileInputStream;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class Database {

    private static final String KEY_PATH = "src/main/java/java207key.json";

    private final Firestore database;

    public Database() {
        if (FirebaseApp.getApps().isEmpty()) {
            try {
                String keyPath = System.getenv("GOOGLE_APPLICATION_CREDENTIALS");
                if (keyPath == null && java.nio.file.Files.exists(java.nio.file.Path.of(".firestore.local.properties"))) {
                    java.util.Properties local = new java.util.Properties();
                    try (FileInputStream config = new FileInputStream(".firestore.local.properties")) { local.load(config); }
                    keyPath = local.getProperty("credentials.path");
                }
                try (FileInputStream serviceAccount = new FileInputStream(keyPath == null ? KEY_PATH : keyPath)) {
                    FirebaseOptions options = FirebaseOptions.builder()
                            .setCredentials(GoogleCredentials.fromStream(serviceAccount)).build();
                    FirebaseApp.initializeApp(options);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        database = FirestoreClient.getFirestore();
    }

    public Firestore getDatabase() {
        return database;
    }
}
