package use_case.signup;
import entity.User;

public class SignupInteractor implements SignupInputBoundary{
    // execute() method is where signup use case starts running its business logic
    final SignupDataAccessInterface signupDataAccessObject;

    public SignupInteractor(SignupDataAccessInterface signupDataAccessObject){
        this.signupDataAccessObject = signupDataAccessObject;
    }

    @Override
    public void execute(SignupInputData inputData) {
        String username = inputData.getUsername();
        String email = inputData.getEmail();
        String password = inputData.getPassword();
        String _repeatPassword = inputData.getRepeatPassword();
        
        if (signupDataAccessObject.existsByUsername(username)){
            System.out.println("Already exists");
        }
        User user = new User(username, password, email);
        signupDataAccessObject.save(user);

    }


}
