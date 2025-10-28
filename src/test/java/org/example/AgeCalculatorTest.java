package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AgeCalculatorTest {
    public int yearsUntil100(int age) {
        return 100 - age;
    }

    @Test
    public void testYearsUntil100_HappyPath() {
        assertEquals(70, yearsUntil100(30), "you have 70 years left until 100.");
    }



    @Test
    public void testYearsUntil100_EdgeCase_Over100() {
        assertEquals(-5, yearsUntil100(105), "you have -5 years left until 100.");
    }
}
