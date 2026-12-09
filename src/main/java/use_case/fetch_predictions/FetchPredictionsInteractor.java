package use_case.fetch_predictions;


import entity.Prediction;
import entity.PredictionOption;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FetchPredictionsInteractor implements FetchPredictionsInputBoundary {
    private final FetchPredictionsOutputBoundary dashboardPresenter;
    private final FetchPredictionsDataAccessInterface fetchPredictionsDataAccessObject;


    public FetchPredictionsInteractor(FetchPredictionsOutputBoundary dashboardPresenter, FetchPredictionsDataAccessInterface fetchPredictionsDataAccessObject){
        this.dashboardPresenter = dashboardPresenter;
        this.fetchPredictionsDataAccessObject = fetchPredictionsDataAccessObject;
    }

    @Override
    public void execute(FetchPredictionsInputData fetchPredictionsInputData){

        try {
        List<Prediction> results = fetchPredictionsDataAccessObject.fetch();

        if (results.isEmpty()){
            dashboardPresenter.prepareFailView("No predictions exist");
        } else {

            List<String> titles = new ArrayList<>();
            List<String> descriptions = new ArrayList<>();
            List<List<String>> optionTitles = new ArrayList<>();
            List<List<Set>> optionVotes = new ArrayList<>();
            List<List<Integer>> optionVoteCounts = new ArrayList<>();
            List<String> authors = new ArrayList<>();

            for (Prediction p : results) {

                titles.add(p.getTitle());
                descriptions.add(p.getDescription());
                List<PredictionOption> options = p.getOptions();
                List<String> tempTitles = new ArrayList<>();
                List<Set> tempVotes = new ArrayList<>();
                List<Integer> tempVoteCounts = new ArrayList<>();
                for (PredictionOption o : options) {
                    tempTitles.add(o.getText());
                    tempVotes.add(o.getVoterIds());
                    tempVoteCounts.add(o.getVoteCount());

                }
                optionTitles.add(tempTitles);
                optionVotes.add(tempVotes);
                optionVoteCounts.add(tempVoteCounts);
                authors.add(p.getAuthor());

            }




            FetchPredictionsOutputData outputData = new FetchPredictionsOutputData(titles, descriptions, optionTitles, optionVotes, optionVoteCounts, authors);

            dashboardPresenter.prepareSuccessView(outputData);
         }
         } catch (RuntimeException ex) {
            dashboardPresenter.prepareFailView("Could not load predictions");
        
         }

    }

    public void switchToCreatePredictionView(){
        dashboardPresenter.switchToCreatePredictionView();
    }

    public void switchToLoginView() {
        dashboardPresenter.switchToLoginView();
    }

    public void switchToFriendListView() { dashboardPresenter.switchToFriendListView(); }


}
