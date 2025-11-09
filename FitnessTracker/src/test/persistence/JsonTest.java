package persistence;

import model.Session;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkSession(String category, double distance, double time, String intensity, Session session) {
        assertEquals(category, session.getCategory());
        assertEquals(distance, session.getDistance());
        assertEquals(time, session.getTime());
        assertEquals(intensity, session.getIntensity());
    }
    
}
