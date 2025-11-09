package ui;

import model.Session;
import model.CompletedSessions;
import javax.swing.*;
import java.awt.*;

// A class for adding a workout in FitnessTrackerGUI
public class AddWorkoutScreen extends JPanel {
    private JTextField distanceBox;
    private JTextField timeBox;
    private JComboBox<String> categoryBox;
    private JComboBox<String> intensityBox;
    private JButton submitButton;

    private CompletedSessions completedSessions;
    private ViewSessionsScreen viewSessionsScreen;
    private BarChart barChart;

    // EFFECTS: constructs the add workout screen with fields for distance, time,
    // category, and intensity
    public AddWorkoutScreen(CompletedSessions completedSessions, ViewSessionsScreen viewSessionsScreen,
            BarChart barChart) {

        setLayout(new GridLayout(6, 2));

        this.completedSessions = completedSessions;
        this.viewSessionsScreen = viewSessionsScreen;
        this.barChart = barChart;

        categoryBox = new JComboBox<>(new String[] { "Running", "Swimming", "Biking" });
        add(new JLabel("Select workout type from the dropdown."));
        add(categoryBox);
        distanceBox = new JTextField();
        add(new JLabel("Enter total distance travelled in km"));
        add(distanceBox);
        timeBox = new JTextField();
        add(new JLabel("Enter workout time in minutes"));
        add(timeBox);
        intensityBox = new JComboBox<>(new String[] { "Easy", "Moderate", "Hard" });
        add(new JLabel("Select the workout intensity"));
        add(intensityBox);

        submitButton = new JButton("Add Workout");
        add(submitButton);

        initButtons();
    }

    // EFFECTS: provides action listeners to submit and back buttons
    private void initButtons() {
        submitButton.addActionListener(e -> submitWorkout());
    }

    // REQUIRES: number is inputted into textfields
    // MODIFIES: this
    // EFFECTS: parses through user input and adds the session
    private void submitWorkout() {
        String category = (String) categoryBox.getSelectedItem();
        double distance = Double.parseDouble(distanceBox.getText());
        double time = Double.parseDouble(timeBox.getText());
        String intensity = (String) intensityBox.getSelectedItem();
        if (distance <= 0 || time <= 0) {
            JOptionPane.showMessageDialog(this, "Please enter a distance and time greater than 0");
            return;
        }
        Session session = new Session(category, distance, time, intensity);
        completedSessions.addSession(session);

        JOptionPane.showMessageDialog(this, "Workout added");
        distanceBox.setText("");
        timeBox.setText("");
        categoryBox.setSelectedIndex(0);
        intensityBox.setSelectedIndex(0);
        viewSessionsScreen.update();
        barChart.updateChart();
    }

}
