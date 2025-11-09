package persistence;

import model.CompletedSessions;
import model.Session;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// modeled from JsonWriter class in JsonSerializationDemo
// Represents a reader that reads fitness tracker from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads completedsessions from file and returns it;
    // throws IOException if an error occurs reading data from file
    public CompletedSessions read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCompletedSessions(jsonObject);

    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();

    }

    // EFFECTS: parses completedsessions from JSON object and returns it
    private CompletedSessions parseCompletedSessions(JSONObject jsonObject) {
        CompletedSessions cs = new CompletedSessions();
        addSessions(cs, jsonObject);
        return cs;
    }

    // MODIFIES: cs
    // EFFECTS: parses sessions from JSON object and adds them to completedsessions
    private void addSessions(CompletedSessions cs, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("completedSessions");
        for (Object json : jsonArray) {
            JSONObject nextSession = (JSONObject) json;
            addSession(cs, nextSession);
        }
    }

    // MODIFIES: cs
    // EFFECTS: parses session from JSON object and adds it to completedSessions
    private void addSession(CompletedSessions cs, JSONObject jsonObject) {
        String category = jsonObject.getString("category");
        double distance = jsonObject.getDouble("distance");
        double time = jsonObject.getDouble("time");
        String intensity = jsonObject.getString("intensity");
        Session session = new Session(category, distance, time, intensity);
        cs.addSession(session);
    }
    
    


    
}
