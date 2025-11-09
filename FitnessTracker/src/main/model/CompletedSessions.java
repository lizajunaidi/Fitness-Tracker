package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import persistence.Writable;

// A class representing a list of completed workout sessions
public class CompletedSessions implements Writable {
    private List<Session> completedSessions;

    // Constructs a list of sessions
    // EFFECTS: creates an empty list of completed sessions
    public CompletedSessions() {
        completedSessions = new ArrayList<Session>();
    }

    // MODIFIES: this
    // EFFECTS: adds new Session to completedSessions with given specifications
    public void addSession(Session session) {
        completedSessions.add(session);
        EventLog.getInstance().logEvent(new Event("Completed session added to list of workout sessions."));

    }

    // MODIFIES: this
    // EFFECTS: removes a Session of given index from completedSessions
    public void removeSession(int index) {
        completedSessions.remove(index);
        String removed = Integer.toString(index + 1);
        EventLog.getInstance()
                .logEvent(new Event("Completed session number " + removed + " removed from workout sessions list."));
    }

    // EFFECTS: returns completed sessions list
    public List<Session> getCompletedSessions() {
        return new ArrayList<>(completedSessions);
    }

    // MODIFIES: this
    // EFFECTS: sets completed sessions list to sessions
    public void setCompletedSessions(List<Session> sessions) {
        this.completedSessions = sessions;
    }

    // MODIFIES: this
    // EFFECTS: converts all sessions in completed sessions list to strings with
    // units
    public List<String> addUnitsCompletedSessions() {
        List<String> withUnitsList = new ArrayList<>();
        for (Session s : this.completedSessions) {
            withUnitsList.add(s.toString());
        }

        return withUnitsList;
    }

    // MODIFIES: this
    // EFFECTS: creates list of paces for each completed session
    public List<String> paceList() {
        List<String> paceList = new ArrayList<>();
        for (Session s : this.completedSessions) {
            paceList.add(String.format("%.2f", s.pace()) + "km/min");
        }

        return paceList;
    }

    // MODIFIES: this
    // EFFECTS: returns fastest pace from list of paces
    public double fastestPace() {
        List<Double> paces = new ArrayList<>();
        for (Session s : this.completedSessions) {
            paces.add(s.getDistance() / s.getTime());
        }
        double fastestPace = 0;
        for (Double pace : paces) {
            fastestPace = Math.max(fastestPace, pace);
        }
        EventLog.getInstance()
                .logEvent(new Event("Fastest pace displayed from completed workout session in workout sessions list"));

        return fastestPace;
    }

    // MODIFIES: this
    // EFFECTS: returns slowest pace from list of paces
    public double slowestPace() {
        List<Double> paces = new ArrayList<>();
        for (Session s : this.completedSessions) {
            paces.add(s.getDistance() / s.getTime());
        }
        double slowestPace = Integer.MAX_VALUE;
        for (Double pace : paces) {
            slowestPace = Math.min(slowestPace, pace);
        }
        EventLog.getInstance()
                .logEvent(new Event("Slowest pace displayed from completed workout session in workout sessions list"));

        return slowestPace;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("completedSessions", completedSessionsToJson());
        return json;
    }

    // EFFECTS: returns sessions in this completedsessions as a JSON array
    private JSONArray completedSessionsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Session session : completedSessions) {
            jsonArray.put(session.toJson());
        }

        return jsonArray;
    }
}
