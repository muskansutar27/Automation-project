package com.practice;

import org.testng.annotations.Test;

public class Atrributes {
@Test
public void testA() {
	System.out.println("test A");
}
@Test(alwaysRun = true,dependsOnMethods = "testA")
public void testB() {
	System.out.println("test B");
}
@Test(dependsOnMethods = "testA")
public void testC() {
	System.out.println("test C");
}
}
