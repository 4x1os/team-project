package use_case.delete_prediction;

import entity.Prediction;

public interface DeletePredictionDataAccessInterface {

    boolean existsByTitle(String title);

    void delete(Prediction prediction);
}
