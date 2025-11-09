package ui;

import model.CompletedSessions;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.io.IOException;

// A class representing a home tab with welcome message
public class HomeTab extends JPanel {
    JButton saveButton;
    JButton loadButton;
    CompletedSessions completedSessions;
    ViewSessionsScreen viewSessionsScreen;
    BarChart barChart;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/completedsessions.json";

    // EFFECTS: creates a home tab with save and load buttons, with a welcome
    // message
    public HomeTab(CompletedSessions completedSessions, ViewSessionsScreen viewSessionsScreen, BarChart barChart) {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        this.completedSessions = completedSessions;
        this.viewSessionsScreen = viewSessionsScreen;
        this.barChart = barChart;

        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JLabel welcomeText = new JLabel("Welcome to your personal fitness tracker!", JLabel.CENTER);

        welcomeText.setFont(new Font("Times New Roman", Font.BOLD, 25));

        add(welcomeText);

        saveButton = new JButton("Save your completed workouts list");
        loadButton = new JButton("Load your completed workouts list");
        saveButton.setPreferredSize(new Dimension(400, 60));
        loadButton.setPreferredSize(new Dimension(400, 60));
        add(saveButton);
        add(loadButton);

        buttonListener();
    }

    // EFFECTS: creates Listener object that listens for action
    public void buttonListener() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Object source = e.getSource();
                buttonClick(source);
            }
        };
        saveButton.addActionListener(buttonListener);
        loadButton.addActionListener(buttonListener);
    }

    // EFFECTS: handles which button is clicked based on source object
    private void buttonClick(Object source) {
        if (source == saveButton) {
            save();
        } else if (source == loadButton) {
            load();
        }
    }

    // EFFECTS: saves data to file
    private void save() {
        try {
            jsonWriter.open();
            jsonWriter.write(completedSessions);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Saved completed sessions to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads CompletedSessions from file
    private void load() { // code modeled after jsonserializationdemo
        try {
            CompletedSessions loadedCompletedSessions = jsonReader.read();
            completedSessions.setCompletedSessions(loadedCompletedSessions.getCompletedSessions());
            viewSessionsScreen.update();
            barChart.updateChart();
            JOptionPane.showMessageDialog(this, "Loaded completed sessions from " + JSON_STORE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Unable to read from file: " + JSON_STORE);
        }
    }
}
