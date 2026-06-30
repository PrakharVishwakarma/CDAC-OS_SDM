package com.sunbeam;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GeometryTests {
	Geometry g;
	@BeforeEach
	void setup() {
		g = new Geometry();
	}
	
	@Test
	void testCalcRectangleArea() {
		int expected = 50;
		int actual = g.calcRectangleArea(10, 5);
		assertEquals(expected, actual);
	}
}
