package persistence;

import model.CompletedSessions;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            CompletedSessions cs = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyCompletedSessions() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCompletedSessions.json");
        try {
            CompletedSessions cs = reader.read();
            assertEquals(0, cs.getCompletedSessions().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralCompletedSessions() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCompletedSessions.json");
        try {
            CompletedSessions cs = reader.read();
            assertEquals(2, cs.getCompletedSessions().size());
            checkSession("Swimming", 5.0, 10.2, "Easy", cs.getCompletedSessions().get(0));
            checkSession("Running", 2.0, 20, "Hard", cs.getCompletedSessions().get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
