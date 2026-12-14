package com.demowebshop.utility;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseClass {
	
	public  String browser;
	public  String url;
	public  String mail;
	public  String password;
	public static WebDriver driver;
	public  WebDriverUtility wu;
	public  WaitUtility wtu;
	@BeforeSuite(alwaysRun = true)
	public void configBeforeSuite() {
		System.out.println("before suite");
	}
	@BeforeTest(alwaysRun = true)
	public void configBeforeTest() {
		System.out.println("before test");
	}
	@BeforeClass(alwaysRun = true)
	public void configBeforeClass() throws FileNotFoundException, IOException {
		System.out.println("before class");
		FileUtility fu=new FileUtility();
		browser=fu.readKeyValue(FrameworkConstants.propath,"browser");
		url=fu.readKeyValue(FrameworkConstants.propath,"applicationUrl");
		mail=fu.readKeyValue(FrameworkConstants.propath,"email");
		password=fu.readKeyValue(FrameworkConstants.propath,"password");
		
	}
	//@Parameters("browser")
	@BeforeMethod(alwaysRun = true)
	public void configBeforeMethod() {
		System.out.println("before method");
		
		if (browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		else if (browser.contains("edge")) {
			driver=new EdgeDriver();
		}else if (browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}
		wu=new WebDriverUtility(driver);
		wu.maximizeTheBrowser();
		wtu=new WaitUtility(driver);
		wtu.globalWait(15);
		wu.openApplication(url);
	}

	@AfterMethod(alwaysRun = true)
	public void configAfterMethod() {
		System.out.println("after method");
		 wu.quitBrowser();
	}
	@AfterClass
	public void configAfterClass() {
		System.out.println("after class");
	}
	@AfterTest
	public void configAfterTest() {
		System.out.println("after test");
	}
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("after suite");
	}

	}
