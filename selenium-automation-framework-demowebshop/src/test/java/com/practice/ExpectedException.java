package com.practice;

import org.testng.annotations.Test;

public class ExpectedException  {
@Test(expectedExceptions = ArithmeticException.class)
public void test() {
	int a=10;
	int b=0;
	int div=a/b;
	System.out.println(div);
}
}
