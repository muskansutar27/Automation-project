package com.practice;

import org.testng.annotations.Test;

public class Test1 extends SampleBase{
@Test
public void testMethod1() throws InterruptedException {
	driver.get("https://www.google.com/");
	Thread.sleep(5000);
}
}
