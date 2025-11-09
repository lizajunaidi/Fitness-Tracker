package ui;

import model.Session;
import model.CompletedSessions;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// A fitness tracker application that allows the user to add and view their workout sessions
public class FitnessTracker {
    private CompletedSessions completedSessions;
    private static final String JSON_STORE = "./data/completedsessions.json";
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the fitness tracker application
    public FitnessTracker() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runFitnessTracker();

    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runFitnessTracker() {
        boolean isProgramRunning = true;
        String command = null;

        init();

        while (isProgramRunning) { // code based on runTeller method in TellerApp
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                isProgramRunning = false;
            } else {
                processCommand(command);
            }

        }

        System.out.println("\nTime to Rest!");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) { // code based on processCommand method in TellerApp
        if (command.equals("a")) {
            addNewSession();
        } else if (command.equals("r")) {
            removeSession();
        } else if (command.equals("v")) {
            viewCompletedSessions();
        } else if (command.equals("p")) {
            displayPaces();
        } else if (command.equals("m")) {
            viewStats();
        } else if (command.equals("l")) {
            loadCompletedSessions();
        } else if (command.equals("s")) {
            saveCompletedSessions();
        } else {
            System.out.println("Selection not valid. Select an option from the display menu");
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes the workout sessions
    private void init() { // code based on init() method in TellerApp
        completedSessions = new CompletedSessions();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() { // code based on displayMenu() in TellerApp
        System.out.println("\nSelect from:");
        System.out.println("\ta -> Add completed workout session");
        System.out.println("\tr -> Remove workout session from completed workouts list");
        System.out.println("\tv -> View list of all completed workouts");
        System.out.println("\tp -> View list of paces for all workout sessions in km/min");
        System.out.println("\tm -> View fastest or slowest pace");
        System.out.println("\ts -> Save work to file");
        System.out.println("\tl -> Load work from file");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: adds a workout session to the completed workouts list
    private void addNewSession() { // based on addNewFlashcard() method from Flashcard lab
        String category = selectCategory();
        this.input.nextLine(); // this line based on playViewMenu() in Flashcard class
        System.out.println("\nEnter the amount of kilometers you traveled:");
        double distance = Double.parseDouble(this.input.nextLine());
        while (distance <= 0) {
            System.out.println("\n Please enter a distance greater than 0");
            System.out.println("\nEnter the total amount of minutes your workout took:");
            distance = Double.parseDouble(this.input.nextLine());
        }
        System.out.println("\nEnter the total amount of minutes your workout took:");
        double time = Double.parseDouble(this.input.nextLine());
        while (time <= 0) { // displays error message when time is <= 0
            System.out.println("\n Please enter a time greater than 0");
            System.out.println("\nEnter the total amount of minutes your workout took:");
            time = Double.parseDouble(this.input.nextLine());
        }
        String intensity = selectIntensity();

        Session session = new Session(category, distance, time, intensity);

        completedSessions.addSession(session);
        System.out.println("\nNew workout session successfully added!");

    }

    // MODIFIES: this
    // EFFECTS: selects the workout category based on user input
    private String selectCategory() {
        System.out.println("\nSelect workout category:");
        System.out.println("\tr -> Running");
        System.out.println("\ts -> Swimming");
        System.out.println("\tb -> Biking");

        String command = input.next();
        command = command.toLowerCase(); // code based on processMenuCommands() method in Flashcard lab
        switch (command) {
            case "r":
                return "Running";
            case "s":
                return "Swimming";
            case "b":
                return "Biking";
            default:
                System.out.println("Invalid option inputted. Please try again.");
                return selectCategory();
        }

    }

    // MODIFIES: this
    // EFFECTS: selects the workout category based on user input
    private void viewStats() {
        System.out.println("\nSelect what you want to view: your slowest or fastest pace:");
        System.out.println("\ts -> Slowest Pace");
        System.out.println("\tf -> Fastest Pace");

        String command = input.next();
        command = command.toLowerCase(); // code based on processMenuCommands() method in Flashcard lab
        List<Session> listOfSession = this.completedSessions.getCompletedSessions();
        if (listOfSession.isEmpty()) {
            System.out.println("Please add a workout session to see your slowest or fastest pace.");
        } else if (command.equals("s")) {
            System.out.println(
                    "Your slowest pace is " + String.format("%.2f", completedSessions.slowestPace()) + "km/min");
        } else if (command.equals("f")) {
            System.out.println(
                    "Your fastest pace is " + String.format("%.2f", completedSessions.fastestPace()) + "km/min");
        } else {
            System.out.println("Selection not valid. Select an option from the display menu");
        }
    }

    // MODIFIES: this
    // EFFECTS: selects the intensity level based on user input
    private String selectIntensity() {
        System.out.println("\nSelect workout category:");
        System.out.println("\te -> Easy");
        System.out.println("\tm -> Moderate");
        System.out.println("\th -> Hard");

        String command = input.next();
        command = command.toLowerCase();
        switch (command) {
            case "e":
                return "Easy";
            case "m":
                return "Moderate";
            case "h":
                return "Hard";
            default:
                System.out.println("Invalid option inputted. Please try again.");
                return selectIntensity();
        }
    }

    // MODIFIES: this
    // EFFECTS: displays a numbered list of completed workouts
    private void viewCompletedSessions() {
        List<Session> completedSessions = this.completedSessions.getCompletedSessions();
        if (completedSessions.isEmpty()) { // first if statement based off displayGivenFlashcards() from flashcard lab
            System.out.println("You have not added a workout session yet.");
        } else {
            System.out.println("Completed Workout Session List:");
            numberSessions();
        }
    }

    // MODIFIES: this
    // EFFECTS: adds numbers to the list of sessions with units
    private void numberSessions() {
        List<String> stringList = this.completedSessions.addUnitsCompletedSessions();
        for (int i = 0; i < stringList.size(); i++) {
            int number = (i + 1);
            System.out.println(number + ".) " + stringList.get(i));
        }
    }

    // MODIFIES: this
    // EFFECTS: adds numbers to the list of paces
    private void numberPaces() {
        List<String> stringList = this.completedSessions.paceList();
        for (int i = 0; i < stringList.size(); i++) {
            int number = (i + 1);
            System.out.println(number + ".) " + stringList.get(i));
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a workout session from the completed workouts list
    private void removeSession() {
        System.out.println(
                "Select the number of the workout session you want to remove. Enter 0 to return to display menu.");
        String command = input.next();
        int number = Integer.parseInt(command);

        if (number == 0) {
            displayMenu();
        } else if (number < 1) {
            System.out.println("This is not a number corresponding to a workout session.");
        } else if (number > completedSessions.getCompletedSessions().size()) {
            System.out.println("This is not a number corresponding to a workout session.");
        } else {
            completedSessions.removeSession(number - 1);
            System.out.println("Selected workout session was removed from your workout list");
        }

    }

    // MODIFIES: this
    // EFFECTS: displays list of paces for each session corresponding to its number
    private void displayPaces() {
        List<String> stringPaces = this.completedSessions.paceList();
        if (stringPaces.isEmpty()) {
            System.out.println("You have not added a workout session yet, no paces to display.");
        } else {
            numberPaces();
        }
    }

    // EFFECTS: saves the CompletedSessions to file
    private void saveCompletedSessions() { // code modeled after jsonserializationdemo
        try {
            jsonWriter.open();
            jsonWriter.write(completedSessions);
            jsonWriter.close();
            System.out.println("Saved completed sessions to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads CompletedSessions from file
    private void loadCompletedSessions() { // code modeled after jsonserializationdemo
        try {
            completedSessions = jsonReader.read();
            System.out.println("Loaded completed sessions from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
