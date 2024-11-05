Contributing members:
  Christoffer Paulsen
  Inga
  Mirjam Liodden
  Milos



Christoffer:

  In this project I have mostly contributed to setting up our pom.xml dependencies throught all releases. Specifically I added JaCoCo Coverage (aggregate reporting), SpringBoot, Maven Surefire and Failsafe (Integration Testing) and Jackson (JSON Serialization and Deserialization). I also set up the project module-structure. The greatest challenge here was version-matching all these plugins and opening different modules in the module-info.java to other modules to not get access errors. 
  For the first release I made the .fxml files using Scenebuilder based on a design the group agreed to on beforehand, whilst for the second release my focus was on the controller logic and mostly tried to work on accessing data across controllers (Constructor Injection not possible with JavaFX) the solution was to use a Singleton Pattern for static references to a single object. For the third release I used CSS to sharpen our design to have a more modern look.
  I have also coded the JSON Serialization and some core logic in our CORE module. For release 3 I worked on some of the controllers and services in our RESTSERVER module. 