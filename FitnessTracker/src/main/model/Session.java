package model;

import org.json.JSONObject;
import persistence.Writable;

// A class representing a session with a category, distance, time, and intensitiy
public class Session implements Writable {
    private String category;
    private double distance; 
    private double time;
    private String intensity;

    // EFFECTS: constructs an excercise session
    public Session(String category, double distance, double time, String intensity) {
        this.category = category;
        this.distance = distance;
        this.time = time;
        this.intensity = intensity;
    }

    // MODIFIES: this
    // EFFECTS: sets the session category to given category
    public void setCategory(String newCategory) {
        this.category = newCategory;

    }

    // MODIFIES: this
    // EFFECTS: sets the session's distance to new, given distance
    public void setDistance(double newDistance) {
        this.distance = newDistance;
    }

    // MODIFIES: this
    // EFFECTS: sets the session's time to new, given time
    public void setTime(double newTime) {
        this.time = newTime;
    }

    // MODIFIES: this
    // EFFECTS: sets the session's intensity to new, given intensity
    public void setIntensity(String newIntensity) {
        this.intensity = newIntensity;
    }

    //EFFECTS: returns the session's category
    public String getCategory() {
        return this.category; 
    }
    
    //EFFECTS: returns the session's distance
    public double getDistance() {
        return this.distance; 
    }

    //EFFECTS: returns the session's time
    public double getTime() {
        return this.time; 
    }

    //EFFECTS: returns the session's intensity
    public String getIntensity() {
        return this.intensity; 
    }

 
    // EFFECTS: returns a string representation of session with units
    @Override
    public String toString() { // code based on toString method in TellerApp
        String distanceStr = String.format("%.2f", distance); // get distance to 2 decimal places as a string
        String timeStr = String.format("%.2f", time); // get timeto 2 decimal places as a string
        return "category = " + category + ", distance = " + distanceStr + "km, time = " + timeStr 
            + "min, intensity = " + intensity;

    }

    // REQUIRES: time must be > 0
    // MODIFIES: this
    // EFFECTS: returns the pace of the session by dividing distance by time
    public double pace() {
        return (distance / time);
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("category", category);
        json.put("distance", distance);
        json.put("time", time);
        json.put("intensity", intensity);
        return json;
    }

}
