package org.sample;

import java.util.List;

import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestResult {
	
	@Test
	public void test1() {
		Result r = JUnitCore.runClasses(A.class,B.class,C.class);
		
		System.out.println("Total Test:"+r.getRunCount());
		System.out.println("Total Failure count:"+r.getFailureCount());
		System.out.println("Total ignore count:"+r.getIgnoreCount());
		System.out.println("Total run time:"+r.getRunTime());
		
		//wasSuccessful
		System.out.println("Suite Level Execution:"+r.wasSuccessful());
		
		//getFailures
		List<Failure> f = r.getFailures();
		
		for (Failure x : f) {
			System.out.println(x);
			System.out.println(x.getMessage());
			System.out.println(x.getException());
		}
		

	}
	

}
