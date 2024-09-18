# Group gr2425 repository 
 
This project is for group 25 in the course IT1901 fall 2024. The project is an application named **Reps&Records** with a purpose of keeping track of progression of gym sessions. 

As a [user](app/core/src/main/java/com/core/User.java) you can create an account with username and password. When using the application, you can create your own [workoutSessions](app/core/src/main/java/com/core/WorkoutSession.java) containing [sets](app/core/src/main/java/com/core/WorkoutSet.java) of [exersices](app/core/src/main/java/com/core/Exercise.java). Here you can track what kind of exercises you have completed, how many repetitions you have done, and how many sets you have in your workout session. 

The exercises is structured to contain a purpose that can be for example legs or arms, depending on what kind of focus you have in the exercise. An exercise also contains mechanics that can be either compound or isolating and a force that can be push or pull. With these attributes connected to the exersices, it is supposed to be easier to choose exercises connected to what kind of purpose you have with your gym sessions. Functionality connected to this is not a part of the MVP.

Every set is containing an exercise, a number of repetitions and amount of kg (if it is a strenght exersice with external load). 

As a user, you can log in or sign up to the application and then continiously add sets of exersices to a workout session. The login page is the first interface you meet as a user, and this is the figma sheet made for inspiration before implementing the user interface: 

<img src="images/login.png" width="200" height="400"> <img src="images/newUser.png" width="200" height="400">