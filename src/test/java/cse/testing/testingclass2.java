package cse.testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testingclass2 {
	testingclass1 cal=new testingclass1();
	@Test
	void test1() {
		int result=cal.add(5,5);
		assertEquals(10,result);
	}
	@Test
	void test2() {
		int result=cal.mul(5, 5);
		assertEquals(25,result);
	}

}
