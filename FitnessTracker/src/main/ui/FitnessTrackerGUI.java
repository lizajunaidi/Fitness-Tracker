package ui;

import model.CompletedSessions;
import model.Event;
import model.EventLog;
import javax.swing.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;

// A fitness tracker application that allows the user to add and view their workout sessions
public class FitnessTrackerGUI extends JFrame {
    public static final int WIDTH = 600;
    public static final int HEIGHT = 600;

    private JTabbedPane sidebar;

    private CompletedSessions completedSessions;
    private ViewSessionsScreen viewSessionsScreen;
    private BarChart barChart;

    // EFFECTS: runs the FitnessTrackerGUI, displays sidebar and tabs
    public FitnessTrackerGUI() {
        super("FitnessTracker");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        completedSessions = new CompletedSessions();
        viewSessionsScreen = new ViewSessionsScreen(completedSessions);
        barChart = new BarChart(completedSessions);

        sidebar = new JTabbedPane();

        sidebar.setTabPlacement(JTabbedPane.LEFT);

        add(sidebar);

        loadTabs();
        windowListener();
        ;

        setVisible(true);

    }

    // MODIFIES: this
    // EFFECTS: adds tabs to sidebar
    private void loadTabs() { // code modeled after SmartHomeUI class of LongFormProblemStarters
        JPanel homeTab = new HomeTab(completedSessions, viewSessionsScreen, barChart);
        JPanel addWorkoutTab = new AddWorkoutScreen(completedSessions, viewSessionsScreen, barChart);
        JPanel removeWorkoutTab = new RemoveWorkoutScreen(completedSessions, viewSessionsScreen, barChart);
        JPanel reportTab = viewSessionsScreen;
        JPanel chartTab = barChart;

        sidebar.add(homeTab, 0);
        sidebar.setTitleAt(0, "Home");
        sidebar.add(addWorkoutTab, 1);
        sidebar.setTitleAt(1, "Add Workout");
        sidebar.add(removeWorkoutTab, 2);
        sidebar.setTitleAt(2, "Remove Workout");
        sidebar.add(reportTab, 3);
        sidebar.setTitleAt(3, "View Sessions");
        sidebar.add(chartTab, 4);
        sidebar.setTitleAt(4, "BarChart");
    }

    // EFFECTS: returns CompletedSessions object controlled by this UI
    public CompletedSessions getCompletedSessions() {
        return this.completedSessions;
    }

    // EFFECTS: creates WindowListener for window closing event to print eventlog
    public void windowListener() {
        WindowAdapter windowAdapter = new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLog(EventLog.getInstance());
            }
        };
        addWindowListener(windowAdapter);
    }

    // EFFECTS: prints eventlog to console
    public void printLog(EventLog el) {
        for (Event next : el) {
            System.out.println(next.toString());
        }

    }

}
