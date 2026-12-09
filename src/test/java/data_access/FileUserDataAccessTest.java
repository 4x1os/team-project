package data_access;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import entity.User;
import entity.UserFactory;

class FileUserDataAccessTest {
    @TempDir
    Path dir;

    @Test
    void createsMissingFileAndPersistsAdminFlag() throws Exception {
        Path csv = dir.resolve("localdata/users.csv");
        UserFactory factory = new UserFactory();

        FileUserDataAccess dao = new FileUserDataAccess(csv.toString(), factory);
        assertTrue(Files.exists(csv));

        dao.save(factory.createUser("alice", "pw", "a@b.c", true));

        FileUserDataAccess reloaded = new FileUserDataAccess(csv.toString(), factory);
        User user = reloaded.getUser("alice");
        assertTrue(user.isAdmin());
        assertEquals("a@b.c", user.getEmail());
    }
}
