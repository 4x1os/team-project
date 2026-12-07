package use_case.predictions;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import data_access.FilePredictionDataAccess;
import entity.PredictionFactory;
import use_case.create_prediction.CreatePredictionDataAccessInterface;
import use_case.create_prediction.CreatePredictionInputData;
import use_case.create_prediction.CreatePredictionInteractor;

public class CreatePredictionInteractorTest {
    @TempDir
    Path dir;


    // junit is evil and deletes the csv files after, but trust me it works
    @Test
    void createRegularPrediction() throws java.io.IOException {
        PredictionFactory predictionFactory = new PredictionFactory();
        CreatePredictionTestPresenter testPresenter = new CreatePredictionTestPresenter();
        CreatePredictionDataAccessInterface testInterface = new FilePredictionDataAccess(
                dir.resolve("localdata/predictions.csv").toString(), dir.resolve("localdata/balances.csv").toString());
        CreatePredictionInteractor interactor = new CreatePredictionInteractor(predictionFactory, testPresenter, testInterface);
        
        
        List<String> options = new ArrayList<>(List.of("apples", "bananas"));
        CreatePredictionInputData inputData = new CreatePredictionInputData("Test", "Test", options, "Me");
        interactor.execute(inputData);
        assertTrue(testPresenter.predictionPassed());
        assertTrue(java.nio.file.Files.readString(dir.resolve("localdata/predictions.csv")).contains("Test,Test,Me,apples,bananas"));
    }
}
