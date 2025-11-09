package persistence;

import model.Session;
import model.CompletedSessions;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            CompletedSessions cs = new CompletedSessions();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWorkroom() {
        try {
            CompletedSessions cs = new CompletedSessions();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCompletedSessions.json");
            writer.open();
            writer.write(cs);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCompletedSessions.json");
            cs = reader.read();
            assertEquals(0, cs.getCompletedSessions().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralCompletedSessions() {
        try {
            CompletedSessions cs = new CompletedSessions();
            cs.addSession(new Session("Biking", 20, 10, "Easy"));
            cs.addSession(new Session("Running", 15, 20, "Moderate"));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCompletedSessions.json");
            writer.open();
            writer.write(cs);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCompletedSessions.json");
            cs = reader.read();
            assertEquals(2, cs.getCompletedSessions().size());
            checkSession("Biking", 20, 10, "Easy", cs.getCompletedSessions().get(0));
            checkSession("Running", 15, 20, "Moderate", cs.getCompletedSessions().get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
