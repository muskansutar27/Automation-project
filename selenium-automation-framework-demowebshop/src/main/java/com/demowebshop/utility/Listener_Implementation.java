package com.demowebshop.utility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listener_Implementation implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log(result.getName()+" Test started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		Reporter.log(result.getName()+" Test passed",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {

		Reporter.log(result.getName()+" Test failure",true);
		try {
			ScreenshotUtility.screenshot(result.getName());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {

		Reporter.log(result.getName()+" Test skipped",true);
	}

	@Override
	public void onStart(ITestContext context) {

		Reporter.log(context.getName()+" Test execution started",true);
	}

	@Override
	public void onFinish(ITestContext context) {

		Reporter.log(context.getName()+" Test execution finished",true);
	}

}
