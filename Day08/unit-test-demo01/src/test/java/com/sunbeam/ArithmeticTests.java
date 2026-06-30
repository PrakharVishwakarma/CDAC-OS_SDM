package com.sunbeam;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArithmeticTests {

	private Arithmetic ar;
	
	@BeforeEach
	void setUp() throws Exception {
		ar = new Arithmetic();
		System.out.println("setUp() called...");
	}

	@Test
	void testAddPositive() {
		int num1 = 22, num2 = 7; // input
		int expected = 29; // output

		int actual = ar.add(num1, num2);
		assertEquals(expected, actual); // if expected == actual, do nothing (test case passed)
										// if expected != actual, throw AssertionException (test case failed)
	}
	@Test
	void testAddNegative() {
		int num1 = 10, num2 = 20; // input
		int unexpected = 29; // output

		int actual = ar.add(num1, num2);
		assertNotEquals(unexpected, actual);		
	}
	@Test
	void testSubtract() {
		int num1 = 22, num2 = 7; // input
		int expected = 15; // output

		int actual = ar.subtract(num1, num2);
		assertEquals(expected, actual);
	}
	@Test
	void testMultiply() {
		int num1 = 22, num2 = 7; // input
		int expected = 154; // output

		int actual = ar.multiply(num1, num2);
		assertEquals(expected, actual);
	}

}
