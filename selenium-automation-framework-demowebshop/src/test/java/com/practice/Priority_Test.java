package com.practice;

import org.testng.annotations.Test;

public class Priority_Test {
@Test(priority = 0,alwaysRun = true)
	public void registrastion() {
		System.out.println("register successfully");
	}
	@Test(priority = 1, dependsOnMethods = "registrastion" )
	public void patientDiagnosis() {
		System.out.println("patient diagnosis");
	}
	@Test(priority = 1,enabled = false,dependsOnMethods = "registrastion")
	public void patientBloodTest() {
		System.out.println("blood test");
	}
	
}
 