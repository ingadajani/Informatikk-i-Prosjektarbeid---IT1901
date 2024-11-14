REST API Documentation for RemoteUserManagerAccess

Base URI
All requests are sent to the base URI:
http://localhost:8080/

Endpoints
1. Get UserManager
- Description: Retrieves the UserManager instance from the server.
- URI: http://localhost:8080/usermanager
- Parameters: none
- Method: GET
- Endpoint: /usermanager
- Request Headers:
- Accept: application/json
- Response:
- Success (200): Returns a JSON representation of UserManager.
- Failure: Throws an exception if the response cannot be parsed.

2. Get All Usernames
- Description: Retrieves a list of all usernames from the remote server.
- URI: http://localhost:8080/api/users
- Parameters: none
- Method: GET
- Endpoint: /api/users
- Request Headers:
- Accept: application/json
- Response:
- Success (200): Returns a JSON array of usernames.
    ["username","name"]
- Failure: Throws an exception if there is an error in the HTTP request or response parsing.

3. Get User by Username
- Description: Fetches a specific user by username.
- URI: http://localhost:8080//api/users/{username}
- Parameters: String username
- Method: GET
- Endpoint: /api/users/{username}
- Replace {username} with the actual username of the user to retrieve.
- Request Headers:
- Accept: application/json
- Response:
- Success (200): Returns a JSON representation of the User object.
    {"username":"tester","password":"Test123!","eMail":"test@tester.com","fullName":"tester tester","workoutList":[],"exerciseDatabase":[{"exerciseName":"Push Up","purpose":"ARMS","mechanics":"COMPOUND","force":"PUSH"},{"more exercises"}]}
- Failure: Throws an exception if the user is not found or there’s an error in response parsing.

4. Create User
- Description: Creates a new user and saves it to the server.
- URI: http://localhost:8080/api/users
- Parameters: User user
- Method: POST
- Endpoint: /api/users
- Request Headers:
- Content-Type: application/json
- Request Body: json
    {"username":"tester","password":"Test123!","eMail":"test@tester.com","fullName":"tester tester","workoutList":[],"exerciseDatabase":[{"exerciseName":"Push Up","purpose":"ARMS","mechanics":"COMPOUND","force":"PUSH"},{"more exercises"}]}
- Response:
- Success (201): Returns the created User object.
- Failure: Throws an exception if there is an error in the HTTP request or response parsing.

5. Create Exercise for User
- Description: Adds a new exercise to a specified user.
- URI: http://localhost:8080/{username}/exercises
- Parameters: User user, Exercise exercise
- Method: POST
- Endpoint: /api/users/{username}/exercises
- Replace {username} with the username for which the exercise is to be added.
- Request Headers:
- Content-Type: application/json
- Request Body: json
    {"exerciseName":"Push Up","purpose":"ARMS","mechanics":"COMPOUND","force":"PUSH"},{"more exercises"}
- Response:
- Success (201): Returns the created Exercise object.
- Failure: Returns an error if the server responds with an unexpected status code.

6. Save UserManager
- Description: Saves the current UserManager to the server.
- URI: http://localhost:8080/usermanager
- Parameters: UserManager userManager
- Method: PUT
- Endpoint: /usermanager
- Request Headers:
- Content-Type: application/json
- Request Body:
- JSON representation of the UserManager object.
- Response:
- Success (200): No response body but a status indicating the request succeeded.
- Failure: Throws an exception if there’s an error in the HTTP request.


