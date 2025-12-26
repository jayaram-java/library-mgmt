package com.velammal.library.basic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

	@BeforeAll
	static void init() {
		System.out.println("Runs once before all tests");
	}

	@AfterAll
	static void cleanUp() {
		System.out.println("Runs once after all tests");
	}

	@BeforeEach
	void setUp() {
		System.out.println("Runs before each test");
	}

	@Test
	void testAddition() {
		int result = 2 + 30;
		assertEquals(5, result);
	}

	@AfterEach
	void tearDown() {
		System.out.println("Runs after each test");
	}

}
