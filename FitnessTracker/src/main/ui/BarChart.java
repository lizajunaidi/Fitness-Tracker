package ui;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
import java.util.List;
import java.util.ArrayList;
import model.Session;
import model.CompletedSessions;
import javax.swing.*;

import java.awt.*;

// A class representing a bar chart of latest paces
public class BarChart extends JPanel {
    private CompletedSessions completedSessions;

    // EFFECTS: creates a barchart that displays three latest paces
    public BarChart(CompletedSessions completedSessions) {
        this.completedSessions = completedSessions;

        JFreeChart barChart = ChartFactory.createBarChart(
                "Paces of latest workouts",
                "Workout",
                "Workout pace (km/min)",
                createDataset());

        ChartPanel chartPanel = new ChartPanel(barChart);

        setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);

        chartPanel.setPreferredSize(new Dimension(200, 500));

    }

    // EFFECTS: creates a dataset which contains three latest paces
    private DefaultCategoryDataset createDataset() {
        List<Double> latestPaces = latestThreePaces();
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        if (latestPaces.isEmpty()) {
            dataset.addValue(0, "Pace", "There are no paces to display");
        } else if (latestPaces.size() > 2) {
            dataset.addValue(latestPaces.get(2), "Pace", "Latest Workout");
            dataset.addValue(latestPaces.get(1), "Pace", "2nd Latest Workout");
            dataset.addValue(latestPaces.get(0), "Pace", "3rd Latest Workout");
        } else if (latestPaces.size() > 1) {
            dataset.addValue(latestPaces.get(1), "Pace", "Latest Workout");
            dataset.addValue(latestPaces.get(0), "Pace", "2nd Latest Workout");
        } else {
            dataset.addValue(latestPaces.get(0), "Pace", "Latest Workout");
        }
        return dataset;
    }

    // EFFECTS: determines the three latest paces
    private List<Double> latestThreePaces() {
        List<Session> sessions = completedSessions.getCompletedSessions();
        List<Double> focusSessions = new ArrayList<>();
        int barCount;
        int size = sessions.size();
        if (size <= 3) {
            barCount = size;
        } else {
            barCount = 3;
        }
        int startPoint = size - barCount;

        for (int i = startPoint; i < size; i++) {
            focusSessions.add(sessions.get(i).pace());
        }
        return focusSessions;
    }

    // MODIFIES: this
    // EFFECTS: updates chart based on changes to completedSessions
    public void updateChart() {
        JFreeChart barChart = ChartFactory.createBarChart(
                "Paces of latest workouts",
                "Workout",
                "Workout pace (km/min)",
                createDataset());

        ChartPanel chartPanel = new ChartPanel(barChart);
        removeAll();
        add(chartPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

}
