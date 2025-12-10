package com.juano.calc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Unit test for simple App.
 */
public class AppTest {
	
	Calculator calculator = new Calculator();

    /**
     * Rigorous Test :-)
     */
	
    @Test
    public void testAddition() {
    	// The test asserts that 2 + 3 should equal 5
        assertEquals(5, calculator.add(2, 3));
    }
    
    @ParameterizedTest
    @CsvSource({
    	"-2, 2, 0",
    	"3, 4, 5",
    	"10, 5, 15"
    })
    public void testAddition(int a, int b, int expected)
    {
    	assertEquals(expected, a, b);
    }
}
