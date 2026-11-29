package com.example.bmicalculator;

import org.junit.Test;
import static org.junit.Assert.*;

public class ExampleUnitTest {
    @Test
    public void testBmiCalculation() {
        double bmi = MainActivity.calculateBmiValue(60.0, 1.70);
        assertEquals(20.76, bmi, 0.01);
        assertEquals("Berat badan normal", MainActivity.getBmiCategory(bmi));
    }
}
