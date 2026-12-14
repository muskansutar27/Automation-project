package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
WebDriver driver;
public WelcomePage(WebDriver driver) {
	this.driver=driver;
	//used to initialize element declare under annotations
	PageFactory.initElements(driver, this);
}
@FindBy(linkText = "Register")
private WebElement registerLink;
public void clickOnRegisterLink() {
	registerLink.click();
}
public WebElement getRegisterLink() {
	return registerLink;
}
@FindBy(linkText = "Log in")
private WebElement loginLink;
public WebElement getLoginLink() {
	return this.loginLink;
}
public void clickOnLoginLink() {
	loginLink.click();
}
@FindBy(linkText = "muskan27@gmail.com")
private WebElement homeLink;

public WebElement getHomeLink() {
	return homeLink;
}



}
