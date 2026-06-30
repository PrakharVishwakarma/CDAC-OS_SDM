package com.sunbeam;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArithmeticTests {
	Arithmetic ar;
	@BeforeEach
	void setup() {
		ar = new Arithmetic();		
	}
	
	@Test
	void testAdd() {
		int expected = 29;
		int actual = ar.add(22, 7);
		assertEquals(expected, actual);
	}
	@Test
	void testMultiply() {
		int expected = 154;
		int actual = ar.multiply(22, 7);
		assertEquals(expected, actual);
	}
}
