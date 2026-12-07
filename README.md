# UofTMarket
## Team Information
**Course** CSC207 - Software Design

**TUT0201** - Group 10

### Team Members
- Tam Ho
- Finn Huang
- Kaden Calvert
- Arthur Xu
- Arianna Sefidi
---
## Project Description
UofT Polymarket is a CSC207 school based Java-based prediction platform project 
designed for any University of Toronto member with a valid email to engage
with university-related events and topics.

Users can create personal accounts using their
university email addresses, access personalized
dashboards, and participate in predictions using
a virtual currency called tBucks (not real)

### Domain
Educational Prediction Platforms and UofT community engagement 

---
## User Stories
### User Story 1 - User Signup
As a member of the UofT community, 
I want to register my valid university email 
so that I can create a personal account and access 
platform 

### User Story 2 - User Login
As a registered user, I want to log in using my credentials
so that I can access my personalized dashboard

### User Story 3
(Add additional user stories as needed.)
---
## Use Cases
### Creating Account
Name: Create a new user account
Primary Actor: A new user to the platform
Preconditions: Has a valid uoft email, no prior account, strong password
Trigger: Pressing the sign up button
Success Outcome: User account has been created and uploaded to the database
Main Success: The user clicks the button, the system validates all their info, the system processes the request,
the system uploads it, the system informs the user of the completion.
Extensions: Invalid email, invalid password, duplicate account.
### User Login
**Name**: Login to an existing user account  

**Primary Actor**: A registered user of the platform 

**Preconditions**: User has already created an account 

**Trigger**: The user enters their credentials and clicks the Login button 

**Success Outcome**: The entered username and password match the credentials stored in
the database, and the user is redirected to their personalized dashboard
### Main Success: 
1. System displays the login screen
2. User enters their username and password
3. User clicks the Login button
4. System checks whether the username exists
5. System verifies the password
6. System retrieves the user's account information
7. System redirects the user to their personalized dashboard

**Extensions**:
- **3a.** Username is empty
- **3b.** Password is empty 
- **4a.** Account does not exist 
- **5a.** Incorrect password 

### Use Case 3
Name:
Primary Actor:
Preconditions:
Trigger:
Success Outcome:
Main Success:
Extensions:
(Add additional use cases as needed.)
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Tam Ho | User Signup & Login |
| Finn Huang | Use Case |
| Kaden Calvert | Use Case |
| Arthur Xu | Use Case |
| Arianna Sefidi | Use Case |
---
## Entities
### User
Represents a registered user of the platform. 
Stores account credentials, university email, administrator status, and account statistics 
### Prediction
(Add additional entities as needed.)
---
## API Usage
**API Name:** Firebase Cloud Firestore 

**Documentation:** [Firebase Cloud Firestore Documentation](https://firebase.google.com/docs/firestore)

**How it is used in the program:**

Our application uses Cloud Firestore as a cloud-based database to provide persistent data storage. It stores and retrieves user account information and prediction data, allowing information to remain available across application sessions.

---
## Design Diagrams [TO-DO]
### UML Class Diagram [TO-DO]
### Sequence Diagrams [TO-DO]
---
## How to Run
1. Navigate to `src/main/java/app/Main.java`.
2. Run the 'Main.java' file. 
3. The application will launch and display the signup screen. 
---
## Notes
[Presentation](https://docs.google.com/presentation/d/1vx4eG1tFwJNpLaCcOh43B04TCkYlIW22EJx-3ylsMPU/edit?usp=sharing)

We tried our best.. I hope.
