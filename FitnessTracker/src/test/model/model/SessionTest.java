package model.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Session;

public class SessionTest {
    Session s1;
    Session s2;
    Session s3;
    
    @BeforeEach
    void runBefore() {
        s1 = new Session("Running", 5, 37.41, "Easy");
        s2 = new Session("Swimming", 1, 20.12, "Hard");
        s3 = new Session("Biking", 11, 40.1, "Moderate");

    }

    @Test
    void testConstructor() {
        assertEquals("Running", s1.getCategory());
        assertEquals("Swimming", s2.getCategory());
        assertEquals("Biking", s3.getCategory());
        assertEquals(5, s1.getDistance());
        assertEquals(1, s2.getDistance());
        assertEquals(37.41, s1.getTime());
        assertEquals(40.1, s3.getTime());
        assertEquals("Easy", s1.getIntensity());
        assertEquals("Hard", s2. getIntensity());
    }

    @Test
    void testSetCategory() {
        s1.setCategory("Running");
        assertEquals("Running", s1.getCategory());
        s2.setCategory("Biking");
        assertEquals("Biking", s2.getCategory());
    }

    @Test
    void testSetDistance() {
        s1.setDistance(5);
        assertEquals(5, s1.getDistance());
        s2.setDistance(35);
        assertEquals(35, s2.getDistance());
    }

    @Test
    void testSetTime() {
        s1.setTime(20.2);
        assertEquals(20.2, s1.getTime());
        s2.setTime(20.12);
        assertEquals(20.12, s2.getTime());
    }

    @Test
    void testSetIntensity() {
        s1.setIntensity("Easy");
        assertEquals("Easy", s1.getIntensity());
        s2.setIntensity("Moderate");
        assertEquals("Moderate", s2.getIntensity());
    }

    @Test
    void testToString() {
        assertTrue(s1.toString().contains("category = Running, distance = 5.00km, time = 37.41min, intensity = Easy"));
    }

    @Test
    void testPace() {
        assertEquals(5 / 37.41, s1.pace());
        assertEquals(1 / 20.12, s2.pace());
    }

}

