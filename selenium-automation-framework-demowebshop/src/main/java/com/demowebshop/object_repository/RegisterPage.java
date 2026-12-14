package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.utility.JavaUtility;

public class RegisterPage {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		//used to initialize element declare under annotations
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="gender-male")
	private WebElement maleb;
	@FindBy(id="gender-female")
	private WebElement femaleb;
	@FindBy(id="FirstName")
	private WebElement fn;
	@FindBy(id="LastName")
	private WebElement ln;
	@FindBy(id="Email")
	private WebElement email;
	@FindBy(id="Password")
	private WebElement pass;
	@FindBy(id="ConfirmPassword")
	private WebElement conpass;
	@FindBy(id="register-button")
	private WebElement regButton;
	
	public WebElement getMale() {
		return maleb;
	}
	public WebElement getFemale() {
		return femaleb;
	}
	public WebElement getFn() {
		return fn;
	}
	
	public WebElement getLn() {
		return ln;
	}
	public WebElement getEmailText() {
		return email;
	}
	public WebElement getPass() {
		return pass;
	}
	public WebElement getConpass() {
		return conpass;
	}
	public WebElement getRegButton() {
		return regButton;
	}
	
	public void regUser(String gender,String fn,String ln,String emailA,int random,String emailB,String pass,String conpass) {
		if(gender.startsWith("male"))
		{
		    maleb.click();
		}
		else 
		{
		    femaleb.click();
		}
	this.fn.sendKeys(fn);
	this.ln.sendKeys(ln);
	this.email.sendKeys(emailA+random+emailB);
	this.pass.sendKeys(pass);
	this.conpass.sendKeys(conpass);
	regButton.click();
	}
	
}
