# SoFitness

## Personal fitness tracker for aerobic excercise

The application will be a personal fitness tracker that will display information regarding a user's workout sessions. Users will select either a running, swimming, or biking category. They will be able to input associated information with that session, including:
- distance traveled
- total workout session time


The application will display statistics about the distance and corresponding times of all sessions associated with the category of the workout. It will include a list of completed workouts. The users will be individuals who regularly do aerobic excercises and specifically want to keep track of their times and distances for running, swimming, or biking workouts. This project is of interest to me because I personally find tracking my workouts is useful for maintaining fitness goals and understanding my progress. Therefore, creating an application that will display data based on past workouts and can continue to be updated would be something I myself would utilize regularly. 

## User Stories
- As a user, I want to be able to add multiple workout sessions to my completed workouts list and specify the time and distance traveled.
- As a user, I want to be able to view the list of workout sessions in my completed workouts list. 
- As a user, I want to be able to select a workout session in my completed workouts list and assign it a level of either easy, moderate, or hard.
- As a user, I want to be able to view my fastest and slowest pace.
- As a user, I want to be able to remove a workout session from my completed workouts list.
- As a user, I want to be able to save my fitness tracker to file (if I so choose).
- As a user, I want to be able to load my to-do list from file (if I so choose).

# Instructions for End User
- You can add a workout session to a completed workouts list by using the two dropdowns and inputting to the two text fields in the addWorkoutPanel to create a workout session, then clicking the button labelled "Add Workout" to add it to a completed workouts list. You can view your completed workouts in the View Sessions panel.
- You can generate the first required action related to the user story "adding multiple workout sessions to a completed workouts list" by putting a number of one of the completed sessions in the text field of the "Remove Workout" tab and clicking the button labelled "Remove Workout". This will remove the corresponding workout session from the completed workouts list.
- You can generate the second required action related to the user story "adding multiple workout sessions to a completed workouts list" by clicking the button labelled "Fastest Pace" in the "View Sessions" tab. This displays the completed session with the highest value of km/min from the list of completed sessions.
- You can locate my visual component by clicking the "BarChart" tab from the sidebar.
- You can save the state of my application by clicking the button labelled "Save your completed workouts list" located in the "Home" tab of the sidebar.
- You can reload the state of my application by clicking the button labelled "Load your completed workouts list" located in the "Home" tab of the sidebar.

# Phase 4: Task 2

Fri Nov 29 12:05:40 PST 2024
Completed session added to list of workout sessions.
Fri Nov 29 12:05:46 PST 2024
Completed session added to list of workout sessions.
Fri Nov 29 12:05:53 PST 2024
Fastest pace displayed from completed workout session in workout sessions list
Fri Nov 29 12:05:56 PST 2024
Slowest pace displayed from completed workout session in workout sessions list
Fri Nov 29 12:06:00 PST 2024
Completed session number 2 removed from workout sessions list.

# Phase 4: Task 3

In my current UML class diagram, there are many associations pointing to the ViewSessionsScreen and BarChart classes. During the design process, I noted for every GUI class that updates the list of completed sessions, these classes need to be updated as well. The way I accomplished this was by BarChart and ViewSessionsScreen, as well as CompletedSessions, fields for the RemoveWorkoutScreen, AddWorkoutScreen classes, and HomeTab class. This is because these classes involved saving, loading, adding to the list, and removing from the list. Then, I was able to use those fields to update my completed sessions list within the classes previously listed.

 In order to reduce the amount of associations I have pointing to these classses, I would use the Observer pattern and refactor the code to make ViewSessionsScreen and BarChart observers. They would listen to the observable, which would be a tab which controls adding, removing, and saving/loading the workout sessions. This would be effective in decoupling these classes from classes such as AddWorkout and RemoveWorkout. This would greatly reduce the complexity of the code and make the classes less dependent on each other, since they currently are very dependent as evidenced by my UML class diagram.