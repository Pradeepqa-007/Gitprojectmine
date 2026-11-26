package org.sample;
import org.junit.Assert;
import org.junit.Test;
public class A{	
	@Test
	public void testA1() {
		System.out.println("Test A1");
	}	
	@Test
	public void testA2() {
		System.out.println("Test A2");
	}	
	@Test
	public void testA3() {
		Assert.assertTrue("TestA3",false);
		System.out.println("Test A3");
	}

}
