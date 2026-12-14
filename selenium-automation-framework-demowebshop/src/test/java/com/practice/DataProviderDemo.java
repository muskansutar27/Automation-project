package com.practice;

import java.lang.annotation.Target;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
@DataProvider(name="student")
public Object[][] getdata() {
	Object[][] data=new Object[][]
			{
		{"Stud1","ram"},
		{"Stud2","sam"},
		{"Stud3","roam"}
		
			};
	return data;
}
@Test(dataProvider = "student")
void studDetails(String stu,String name)
{
	System.out.println("name of "+stu+" is "+name);
}
}
