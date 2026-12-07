package data_access;

import entity.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class PredictionDataAccessTest {
    private Map<String, Object> stored() {
        Map<String, Object> data = new HashMap<>();
        data.put("title", "Question"); data.put("description", "Description"); data.put("author", "author");
        data.put("option1title", "Yes"); data.put("option2title", "No");
        data.put("option1users", false); data.put("option2users", false);
        return data;
    }

    @Test void legacyArraysAndFalseFieldsLoadWithoutLosingOwners() {
        Map<String, Object> data = stored();
        data.put("option1users", Arrays.asList("alice", "bob"));
        Prediction prediction = PredictionDataAccess.readPrediction(data);
        assertEquals(2, prediction.getOptions().get(0).getVoteCount());
        assertEquals(0, prediction.getOptions().get(1).getVoteCount());
        assertEquals("author", prediction.getAuthor());
        assertThrows(IllegalArgumentException.class, () -> prediction.purchaseVotes(new User("alice", "p", "e"), "No", 1));
    }

    @Test void quantityMapsOverrideLegacyUniqueUserCounts() {
        Map<String, Object> data = stored();
        data.put("option1users", Collections.singletonList("alice"));
        data.put("option1votes", Collections.singletonMap("alice", 12L));
        Prediction prediction = PredictionDataAccess.readPrediction(data);
        assertEquals(12, prediction.getOptions().get(0).getVoteCount());
        assertEquals(12, prediction.getOptions().get(0).getQuantity("alice"));
        assertThrows(UnsupportedOperationException.class, () -> prediction.getOptions().get(0).getVotes().put("alice", 900));
    }

    @Test void corruptQuantitiesAndLostOwnershipAreRejectedRatherThanReset() {
        Map<String, Object> data = stored();
        for (Object amount : Arrays.asList(-1L, 0L, 1.5, "bad")) {
            data.put("option1votes", Collections.singletonMap("alice", amount));
            assertThrows(RuntimeException.class, () -> PredictionDataAccess.readPrediction(data));
        }
        data.remove("option1votes"); data.put("option1users", true);
        assertThrows(IllegalArgumentException.class, () -> PredictionDataAccess.readPrediction(data));
    }
}
