package com.practice;

import org.testng.annotations.Test;

public class InvocationCount {
	@Test(invocationCount = 4)
	public void testA() {
		System.out.println("test A");
	}
	@Test(timeOut = 3000)
	public void testB() throws InterruptedException {
		System.out.println("test B");
		Thread.sleep(5000);
	}
}
