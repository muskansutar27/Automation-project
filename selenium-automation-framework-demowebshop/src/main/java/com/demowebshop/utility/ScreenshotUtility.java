package com.demowebshop.utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
public static void screenshot(String testName) throws IOException {
	JavaUtility ju=new JavaUtility();
	TakesScreenshot ts=(TakesScreenshot)BaseClass.driver;
	File src=ts.getScreenshotAs(OutputType.FILE);
	File trg=new File(FrameworkConstants.fileScreenshot+testName+ju.getTimeStamp()+".png");
	FileHandler.copy(src, trg);
}
}
