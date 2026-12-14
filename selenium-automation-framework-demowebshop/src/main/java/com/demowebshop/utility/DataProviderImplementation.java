package com.demowebshop.utility;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderImplementation {
@DataProvider(name="Registerdata")
public static Object[][] getregistrationData() throws IOException
{
	ExcelUtitlity eu=new ExcelUtitlity();
	return eu.getMultipleDataSets("sheet1");
}
}
