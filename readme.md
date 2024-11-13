# Group gr2425 repository

[Open in Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2024/gr2425/gr2425?new)

This project is for group 25 in the course IT1901 fall 2024. The project is an application named **Reps&Records** with a purpose of keeping track of progression of gym sessions.

**How to run this application**

To run this application you have to have java and maven installed. After cloning the repository locally to your computer, you have to change to the correct directiory by following this instructions in the terminal: 

`cd app`
`mvn clean install`
`cd app/fxui`
`mvn javafx:run`

**How to run the tests**

To run the tests for the project, you have to change the directory to app, and then enter the following command in the terminal: 

`mvn test`

## Project setup

**Java Version**

This project requires Java version 11 or later.

**Maven Version**

This project uses Maven version 3.9.9 or later.

**Dependencies**

This project requires the following dependencies:

- JUnit version 4.11 for testing

- org.junit.jupiter version 5.7.0 for JUnit testing

- org.openjfx version 21 for JavaFX

## AI usage

This project is an opportunity to learn how to develop an application from scratch, and we think that it is better to have simple code made by our own, than heavy functionality made with AI. if we still have used artificial intelligence, mainly focused on language models as ChatGPT and Claude, this will be commented in the documentation for the current part of the project.

**This file is describing wished functionality for the completed product, and all of the features will not be completed in the first releases**

## Functionality

As a [user](app/core/src/main/java/com/core/User.java), you can either create a new account with a name, email, username, and password, or log into an existing account. Upon successful login, you are directed to the Reps&Records homepage. Here, you’ll see a graph showing the time spent on workouts over the last 30 days. Each workout session you log adds a red line on the graph, indicating the minutes tracked for each date.

Underneath the graph, there are two buttons for tracking a new workout session. On the left side you can create a new [workoutSession](app/core/src/main/java/com/core/WorkoutSession.java) of [exersices](app/core/src/main/java/com/core/Exercise.java) containing [sets](app/core/src/main/java/com/core/WorkoutSet.java), and on the right side you can repeat workout sessions you have tracked earlier. 

The navigation bar at the bottom links to the “Exercises” page. Here, users start with a set of basic exercises but can add or remove exercises freely. You can remove exercises you don´t need, and add own exercises to the database. These exercises can easily be used in the workout sessions. 

When logging a workout, you can add exercises from the database or create new ones directly within the session, which will then be saved for future use. For each exercise, you can add multiple sets and log repetitions and weight as you go. After completing a workout, a line indicating time spent is added to the homepage graph, and the session becomes available for future repetition. To save the session you clock on "Cancel", and then "Finish and save". Repeated sessions include the same exercises, but sets and repetitions will be blank for new input.

Exercises are organized by attributes like purpose (for example legs or arms), mechanics (compound or isolation), and force type (push or pull), making it easier to select exercises that align with specific workout goals. In future versions of the application, it would be exciting to add a feature that generates complete workout templates, using these attributes to create personalized sessions.

## Work habits 

During the project we have used Scrum practices such as daily standups, sprint planning and retrospectives. More information about this process is in the designated release markdown files. 

Before starting implementing code to the project, we created Figma sheets for the different screens we wanted to include in our project. You can see some of the screens we created as inspiration underneath. 

<img src=".docs/images/login.png" width="150"> 

<img src=".docs/images/newUser.png" width="150"> 

<img src=".docs/images/mainPage.png" width="150"> 

<img src=".docs/images/newSession.png" width="150"> 

<img src=".docs/images/workoutSession.png" width="150"> 

<img src=".docs/images/addExercise.png" width="150"> 

<img src=".docs/images/newExercise.png" width="150"> 

<img src=".docs/images/exercise.png" width="150"> 

<img src=".docs/images/workoutSession2.png" width="150"> 

<img src=".docs/images/exitOptions.png" width="150"> 