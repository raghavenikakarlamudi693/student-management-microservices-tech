package com.org.student;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;

//@SpringBootTest
class StudentServiceApplicationTests {

	/*@Test
	void contextLoads() {
	}*/
	
	@Test
	void testAddition()
	{
		int a = 10;
		int b = 20;
		
		int actual = a+b;
		
		assertEquals(30,actual);
		
	}

}
