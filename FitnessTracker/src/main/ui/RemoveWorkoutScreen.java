package ui;

import model.CompletedSessions;
import javax.swing.*;
import java.awt.*;

// A class representing the tab for removing workouts in the GUI
public class RemoveWorkoutScreen extends JPanel {
    private JButton submitButton;
    private JTextField removeTextField;

    private CompletedSessions completedSessions;
    private ViewSessionsScreen viewSessionsScreen;
    private BarChart barChart;

    // EFFECTS: creates a remove workout tab with a textfield
    public RemoveWorkoutScreen(CompletedSessions completedSessions, ViewSessionsScreen viewSessionsScreen,
            BarChart barChart) {
        this.completedSessions = completedSessions;
        this.viewSessionsScreen = viewSessionsScreen;
        this.barChart = barChart;

        setLayout(new GridLayout(0, 1));

        removeTextField = new JTextField();
        add(new JLabel("Enter the number of the completed workout session you would like to remove."));
        add(removeTextField);

        submitButton = new JButton("Remove Workout");
        add(submitButton);

        initButtons();

    }

    // EFFECTS: provides action listeners to submit and back buttons
    private void initButtons() {
        submitButton.addActionListener(e -> removeWorkout());
    }

    // REQUIRES: number is inputted into removeTextField
    // MODIFIES: this
    // EFFECTS: parses through user input and removes the session
    private void removeWorkout() {
        int removedSession = Integer.parseInt(removeTextField.getText());
        if (removedSession <= 0 || removedSession > completedSessions.getCompletedSessions().size()) {
            JOptionPane.showMessageDialog(this, "This is not a number corresponding to a workout session.");
            return;
        } else {
            completedSessions.removeSession(removedSession - 1);
            removeTextField.setText("");
            viewSessionsScreen.update();
            barChart.updateChart();
            JOptionPane.showMessageDialog(this, "Selected workout session was removed from your workout list.");
        }

    }

}
