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

As a [user](app/core/src/main/java/com/core/User.java) you can create an account with username and password. When using the application, you can create your own [workoutSessions](app/core/src/main/java/com/core/WorkoutSession.java) containing [sets](app/core/src/main/java/com/core/WorkoutSet.java) of [exersices](app/core/src/main/java/com/core/Exercise.java). Here you can track what kind of exercises you have completed, how many repetitions you have done, how much kg you have lifted and how many sets you have completed in your workout session.

The exercises is structured to contain a purpose that can be for example legs or arms, depending on what kind of focus you have in the exercise. An exercise also contains mechanics that can be either compound or isolating and a force that can be push or pull. With these attributes connected to the exersices, it is supposed to be easier to choose exercises connected to what kind of purpose you have with your gym sessions.

Every set is containing an exercise, a number of repetitions and amount of kg (if it is a strenght exersice with external load).

As a user, you can log in or sign up to the application and then continiously add sets of exersices to a workout session. The login page is the first interface you meet as a user, and this is the figma sheet made for inspiration before implementing the user interface:

<img src="docs/images/login.png" width="200" height="400"> <img src="docs/images/newUser.png" width="200" height="400">

Within furter development, the interface looks different in the actual application, but the Figma sheets were our inspiration. 

When logged in with an existing user or signing up as a new user, you come to the home page that is supposed to show a graph of the time you have completed working out the last 30 days. There will be a navigation tab in the bottom part of the screen, and two buttons. One for adding a new workout session, and another for repeating an existing one. If the user wants to create a new workout session, they will be navigated to a page for that. When creating a new workout you will get options to name the workout, choose kind of workout and intensity. When the workout session is created, there will be a timer that tracks minutes used on the session, and you can add sets of exercises. When adding a new exercise to your session, you also add it to your personal database of exercises, and you can reuse it in new workout sessions later. After adding an existing or creating a new exercise in your workout session, you create a new set. Here you can add sets of the exercise with different number of repetitions and amount of kg added, both for warmup and working sets. When the workout session is completed, the user has a complete workout with different exercises containing several sets with a number of repititions and external weight. If you press the "Exit" button, you can choose between exit, or exit and save. Exit is supposed to save your workout, but only as a completed session, and not as a template for later workouts. If you choose exit and save, the session will also be saved as a template for later workouts, so you can create your favorite workout sessions and reuse them without creating new sessions for each time attending the gym. 

<img src="docs/images/mainPage.png" width="200" height="400"> <img src="docs/images/newSession.png" width="200" height="400"> <img src="docs/images/workoutSession.png" width="200" height="400"> <img src="docs/images/addExercise.png" width="200" height="400"> <img src="docs/images/newExercise.png" width="200" height="400"> <img src="docs/images/workoutSession2.png" width="200" height="400"> <img src="docs/images/exercise.png" width="200" height="400"> <img src="docs/images/exitOptions.png" width="200" height="200">
