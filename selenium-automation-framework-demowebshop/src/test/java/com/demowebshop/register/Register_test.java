package com.demowebshop.register;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;

import org.testng.annotations.Test;

import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utility.BaseClass;
import com.demowebshop.utility.DataProviderImplementation;
import com.demowebshop.utility.ExcelUtitlity;
import com.demowebshop.utility.JavaUtility;
import org.testng.annotations.Listeners;
import com.demowebshop.utility.Listener_Implementation;
@Listeners(Listener_Implementation.class)

public class Register_test extends BaseClass {
@Test(groups = {"Smoke","Regression"})
	public void registerUser() throws FileNotFoundException, IOException {
	ExcelUtitlity eu=new ExcelUtitlity();

    String gender=eu.readCellData("sheet1", 1, 0);
    String fn=eu.readCellData("sheet1", 1, 1);
    String ln=eu.readCellData("sheet1", 1, 2);
    String e1=eu.readCellData("sheet1", 1, 3);
    String e2=eu.readCellData("sheet1", 1, 4);
    String pass=eu.readCellData("sheet1", 1, 5);
	JavaUtility ju=new JavaUtility();
	WelcomePage wp=new WelcomePage(driver);
	RegisterPage rp=new RegisterPage(driver);
	RegisterResultPage rrp=new RegisterResultPage(driver);
	wp.clickOnRegisterLink();
rp.regUser(gender,fn, ln, e1,ju.getRandom(), e2, pass, pass);
Assert.assertTrue(rrp.getmsg().isDisplayed());
	}
@Test(dataProvider = "Registerdata",dataProviderClass = DataProviderImplementation.class)
public void registerMultipleUser(String gender,String fn,String ln,String emailA,String emailB,String pass,String conpass)
{
	ExcelUtitlity eu=new ExcelUtitlity();
	JavaUtility ju=new JavaUtility();
	WelcomePage wp=new WelcomePage(driver);
	RegisterPage rp=new RegisterPage(driver);
	RegisterResultPage rrp=new RegisterResultPage(driver);
	wp.clickOnRegisterLink();
rp.regUser(gender,fn, ln, emailA,ju.getRandom(), emailB, pass, pass);
Assert.assertTrue(rrp.getmsg().isDisplayed());
}
}
