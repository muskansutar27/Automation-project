package com.demowebshop.utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {
		
		WebDriver driver;
		public WebDriverUtility(WebDriver driver) {
			this.driver=driver;
		}
		//maximize the browser
		public void maximizeTheBrowser() {
			driver.manage().window().maximize();
		}
		//terminate the browser
		public void quitBrowser() {
			driver.quit();
		}
		//open application
		public void openApplication(String url) {
			driver.get(url);
		}
		//Fetch the Title
		public String getTitle() {
			return driver.getTitle();
		}
				
		//Fetch the Url
		 public String getCurrentUrl() {
			return driver.getCurrentUrl();
		}
		//Fetch window handle
		 public String getWindowHandle() {
			return driver.getWindowHandle();
						
					
		}
		 //Fetch window handles
				
		  public  Set<String> getWindowHandles() {
			return driver.getWindowHandles();
		}
		 //Navigate to new application
		  public void navigateToNewApplication(String url) {
			driver.navigate().to(url);
		}
		  //Refresh the page
		  public void refreshTheBrowser() {
			driver.navigate().refresh();
					}
					
			//handle the new window
			public void switchToNewTab(String pageTitle) {
			for(String winId:driver.getWindowHandles()) {
			driver.switchTo().window(winId);
			if(driver.getTitle().contains(pageTitle)) {
			break;
							}
						}
					}
				
				
				
			
			
		}

