package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		//used to initialize element declare under annotations
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="Email")
	private WebElement emailText;
	@FindBy(id="Password")
	private WebElement passwordText;
	@FindBy(css="[value='Log in']")
	private WebElement loginButton;
	public WebElement getEmailText() {
		return emailText;
	}
	public WebElement getPasswordText() {
		return passwordText;
	}
	public WebElement getLoginButton() {
		return loginButton;
	}
	public void loginUser(String validEmail,String validPassword) {
		emailText.sendKeys(validEmail);
		passwordText.sendKeys(validPassword);
		loginButton.click();
	}
}
