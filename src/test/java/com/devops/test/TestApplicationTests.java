package com.devops.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TestApplicationTests {

	 @Test
    public void testAdd() {
        assertEquals(5, TestApplication.add(2, 3));
        assertEquals(0, TestApplication.add(-1, 1));
        assertEquals(-5, TestApplication.add(-2, -3));
    }
    
    @Test
    public void testMultiply() {
        assertEquals(6, TestApplication.multiply(2, 3));
        assertEquals(-6, TestApplication.multiply(2, -3));
        assertEquals(0, TestApplication.multiply(0, 5));
    }

}
