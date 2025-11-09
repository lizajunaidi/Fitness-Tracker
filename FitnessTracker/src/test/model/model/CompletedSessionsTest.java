package model.model;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.CompletedSessions;
import model.Session;

public class CompletedSessionsTest {
    Session s1;
    Session s2;
    Session s3;
    CompletedSessions c1;
    CompletedSessions c2;

    @BeforeEach
    void runBefore() {
        s1 = new Session("Running", 5, 37.41, "Easy");
        s2 = new Session("Swimming", 1, 20.12, "Hard");
        s3 = new Session("Biking", 11, 40.1, "Moderate");
        c1 = new CompletedSessions();
        c1.addSession(s1);
        c2 = new CompletedSessions();
    }

    @Test
    public void testConstructor() {
        assertTrue(c2.getCompletedSessions().isEmpty());
    }

    @Test
    public void testAddSession() {
        c1.addSession(s2);
        assertEquals(2, c1.getCompletedSessions().size());
        assertTrue(c1.getCompletedSessions().contains(s2));
        c2.addSession(s1);
        assertEquals(1, c2.getCompletedSessions().size());
        assertTrue(c2.getCompletedSessions().contains(s1));
    }

    @Test
    public void testAddMultipleSessions() {
        c2.addSession(s1);
        c2.addSession(s2);
        assertEquals(2, c2.getCompletedSessions().size());
        assertTrue(c2.getCompletedSessions().contains(s1));
        assertTrue(c2.getCompletedSessions().contains(s2));
        
    }

    @Test
    public void testSetCompletedSessions() {
        List<Session> sessions = new ArrayList<>();
        sessions.add(s1);
        sessions.add(s2);
        c1.setCompletedSessions(sessions);
        assertEquals(c1.getCompletedSessions(), sessions);
    }

    
    @Test
    public void testRemoveSession() {
        c1.addSession(s2);
        c1.removeSession(1);
        assertFalse(c1.getCompletedSessions().contains(s2));
        assertEquals(1, c1.getCompletedSessions().size());
    }

    @Test
    public void testAddUnitsCompletedSessions() {
        c1.addSession(s2);
        List<String> stringList = new ArrayList<>();
        stringList.add(s1.toString());
        stringList.add(s2.toString());
        assertEquals(stringList, c1.addUnitsCompletedSessions());
    }

    @Test 
    public void testPaceList() {
        c1.addSession(s2);
        List<String> stringList = new ArrayList<>();
        stringList.add("0.13km/min");
        stringList.add("0.05km/min");
        assertEquals(stringList, c1.paceList());
    }

    @Test
    public void testFastestPace() {
        c1.addSession(s2);
        c1.addSession(s3);
        assertEquals(11 / 40.1, c1.fastestPace());
    }

    @Test
    public void testSlowestPace() {
        c1.addSession(s2);
        c1.addSession(s3);
        assertEquals(1 / 20.12, c1.slowestPace());
    }

}


