package com.practice;

import org.testng.annotations.Test;

public class Test2 extends SampleBase {
	@Test
	public void testMethod2() throws InterruptedException {
		driver.get("https://github.com/");
		Thread.sleep(5000);
	}
}
