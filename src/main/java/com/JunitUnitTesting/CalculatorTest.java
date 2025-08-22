package com.JunitUnitTesting;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class CalculatorTest {

	@Test
	void add() {
		int  actualOutput = Calculator.add(2,2);
		int expectedOutput = 4;
		assertEquals(expectedOutput, actualOutput);
	}
	
	@Test
	void add1() {
		int  actualOutput = Calculator.add(30,20);
		int expectedOutput = 50;
		assertEquals(expectedOutput, actualOutput,"tappu chesav chusuko");
	}
	
	@Test
	void add2() {
		int  actualOutput = Calculator.add(8,2);
		int expectedOutput = 10;
		assertEquals(expectedOutput, actualOutput,()->"hello tappu chesav chusuko");
	}
	
	@Test
	void sort() {
		int[]  actualOutput = {2,4,6,8};
		int[] expectedOutput = {4,2,6,8};
		Arrays.sort(expectedOutput);
		assertEquals(expectedOutput, actualOutput);
	}

}

