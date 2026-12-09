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

### User Story 3 - Friend System
As a user of the app, I want to be able to manage my
friend list and friend requests so that I can 
connect with the people I know. 

---
## Use Cases
### Creating Account
**Name**: Create a new user account
**Primary Actor**: A new user to the platform
**Preconditions**: Has a valid uoft email, no prior account, strong password
**Trigger**: Pressing the sign up button
**Success Outcome**: User account has been created and uploaded to the database
**Main Success**: The user clicks the button, the system validates all their info, the system processes the request,
the system uploads it, the system informs the user of the completion.
**Extensions**: Invalid email, invalid password, duplicate account.

### User Login
**Name**: Login to an existing user account
**Primary Actor**: A registered user of the platform
**Preconditions**: User has already created an account
**Trigger**: The user enters their credentials and clicks the Login button
**Success Outcome**: The entered username and password match the credentials stored in
the database, and the user is redirected to their personalized dashboard
**Main Success**: 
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

### View FriendList
**Name**: View friend list
**Primary Actor**: A registered user of the platform
**Preconditions**: User is logged in and viewing main dashboard page
**Trigger**: User clicks the Friend List button from the main dashboard
**Success Outcome**: Redirects user from dashboard to a personalised friend list page 
**Main Success**: 
1. User clicks Friend List
2. System checks if username exists in friendship database
3. System fetches user friend list
4. System updates view to show their friend list
6. System redirects user to friend list page
**Extensions**: search feature to search for a specific friend

### Send a friend request
**Name**: Send a friend request
**Primary Actor**: A registered user of the platform
**Preconditions**: User is logged in and viewing friend request page, recipient is a valid registered user, users are not already friends, the user does not already have an existing pending request to the recipient, the user does not have an existing incoming request from the recipient
**Trigger**: User clicks Yes button when prompted to send recipient a friend request
**Success Outcome**: Updates both user files in database to reflect new request created
**Main Success**:
1. User clicks Yes on pop up to confirm sending a friend request
2. System checks request is valid (if not, show failure pop up message)
3. System updates database by creating record of a new pending request to the recipient in user data document
4. System updates database by creating record of a new incoming request from the user in the recipient data document
5. System displays success pop up message
**Extensions**: allow users to send a note along with their request, notify user if recipient accepts

### Cancel a friend request
**Name**: Cancel pending friend request
**Primary Actor**: A registered user of the platform
**Preconditions**: User is logged in and viewing friend request page, a valid pending request from the user to a recipient exists
**Trigger**: User selects recipient in pending requests lists and clicks cancel request button
**Success Outcome**: Updates both user files in database to delete the request
**Main Success**:
1. User selects recipient from pending request list on friend request page
2. User clicks on cancel request button
3. System verifies validity of request
4. System updates database by deleting the pending request to the recipient from the user data document
5. System updates database by deleting the incoming request from the user in the recipient's data document
6. System refreshes view to delete recipient from pending request list
**Extensions**: allow user to view list of cancelled requests and easily resend from there

### Accepting a friend request
**Name**: Accept a friend request
**Primary Actor**: A registered user on the platform
**Preconditions**: User is logged in and viewing friend request page, a valid incoming request from a sender to the user exists
**Trigger**: User selects the sender username from incoming request list and clicks accept
**Success Outcome**: Updates both user files in database to delete record of request and add users as friends
**Main Success**: 
1. User selects sender from incoming requests list on friend request page
2. User clicks on accept button 
3. System verifies validity of the request (ie. existence of the incoming request)
4. System updates database by deleting the pending request to the user from the sender's data document
5. System updates database by deleting the incoming request from the sender from the user's data document
6. System updates both users' data documents by adding the other to the friend list
7. System refreshes view to delete incoming request from view
**Extensions**: track how long users have been friends for

### Rejecting a friend request
**Name**: Reject a friend request
**Primary Actor**: A registered user on the platform
**Preconditions**: User is logged in and viewing friend request page, a valid incoming request from a sender to the user exists
**Trigger**: User selects the sender username from incoming request list and clicks reject
**Success Outcome**: Updates both user files in database to delete record of request
**Main Success**:
1. User selects sender from incoming requests list on friend request page
2. User clicks on reject button
3. System verifies validity of the request (ie. existence of the incoming request)
4. System updates database by deleting the pending request to the user from the sender's data document
5. System updates database by deleting the incoming request from the sender from the user's data document
7. System refreshes view to delete incoming request from view
**Extensions**: block user from sending unwanted friend requests

(Add additional use cases as needed.)
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Tam Ho | User Signup & Login |
| Finn Huang | Friend list and requests |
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

Our application uses Cloud Firestore as a cloud-based database to provide persistent data storage. 
It stores and retrieves user account information and prediction data, allowing information to remain available across application sessions.
It also stores and retrieves user friendship data, including their friend list, incoming friend requests, and pending friend requests.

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
KNOWN BUGS: 
- Friend request view doesn't show pending requests and incoming requests until sending a new friend request refreshes the view :(