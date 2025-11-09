package ui;

import model.CompletedSessions;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

// A class representing displayed completed workout sessions information
public class ViewSessionsScreen extends JPanel {

    private JButton fastestButton;
    private JButton slowestButton;
    private JTextArea displayedSessions;
    private CompletedSessions completedSessions;

    // EFFECTS: creates a ViewSessionsScreen displaying completed workouts with pace
    // buttons
    public ViewSessionsScreen(CompletedSessions completedSessions) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.completedSessions = completedSessions;

        displayedSessions = new JTextArea();
        displayedSessions.setEditable(false);
        JScrollPane scrollableSessions = new JScrollPane(displayedSessions);

        add(scrollableSessions, BorderLayout.CENTER);

        fastestButton = new JButton("See Fastest Pace");
        slowestButton = new JButton("See Slowest pace");

        add(fastestButton);
        add(slowestButton);

        buttonListeners();
        displaySessions();

    }

    // EFFECTS: creates Listener object that listens for action
    public void buttonListeners() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object source = e.getSource();
                buttonClick(source);
            }
        };
        fastestButton.addActionListener(buttonListener);
        slowestButton.addActionListener(buttonListener);
    }

    // EFFECTS: handles which button is clicked based on source object
    private void buttonClick(Object source) {
        if (source == fastestButton) {
            displayFastest();
        } else if (source == slowestButton) {
            displaySlowest();
        }
    }

    // MODIFIES: this
    // EFFECTS: displays the completed sessions in a numbered list
    private void displaySessions() {
        if (completedSessions.getCompletedSessions().isEmpty()) {
            displayedSessions.setText("You haven't added a workout session yet.");
            return;
        }
        List<String> stringList = this.completedSessions.addUnitsCompletedSessions();
        displayedSessions.setText("");
        for (int i = 0; i < stringList.size(); i++) {
            int number = (i + 1);
            displayedSessions.append(number + ".) " + stringList.get(i) + "\n");
        }
    }

    // EFFECTS: creates a JOptionPane for fastest Pace
    private void displayFastest() {
        if (completedSessions.getCompletedSessions().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You need to add a workout session to see fastest pace.");
        } else {
            double fastestPace = completedSessions.fastestPace();
            String fastestPaceString = String.format("%.2f", fastestPace);
            JOptionPane.showMessageDialog(this, "Your fastest pace is " + fastestPaceString + "km/min");
        }
    }

    // EFFECTS: creates a JOptionPane for slowestPace
    private void displaySlowest() {
        if (completedSessions.getCompletedSessions().isEmpty()) {
            JOptionPane.showMessageDialog(this, "You need to add a workout session to see slowest pace.");
        } else {
            double slowestPace = completedSessions.slowestPace();
            String slowestPaceString = String.format("%.2f", slowestPace);
            JOptionPane.showMessageDialog(this, "Your slowest pace is " + slowestPaceString + "km/min");
        }
    }

    // EFFECTS: updates display sessions and makes new sessions added
    public void update() {
        displaySessions();
    }

    // EFFECTS: returns CompletedSessions object
    public CompletedSessions getCompletedSessions() {
        return this.completedSessions;
    }

}
