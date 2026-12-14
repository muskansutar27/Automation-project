package com.demowebshop.utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {
	//implicit wait
	WebDriver driver;
	public WaitUtility(WebDriver driver) {
		this.driver=driver;
	}
	//implicitly wait
	public void globalWait(long secondsToWait) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds( secondsToWait));
	}
	
	//explicit wait
	//element to be clickable
	public void waitTillElementIsClickable(long secondsToWait,WebElement target) {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(secondsToWait));
	wait.until(ExpectedConditions.elementToBeClickable(target));
	

}

    //element to be visible
   public void waitTillElementIsVisible(long secondsToWait,WebElement target) {
   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(secondsToWait));
   wait.until(ExpectedConditions.visibilityOf(target));
   }
}
