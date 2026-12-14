package com.demowebshop.login;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utility.BaseClass;
import com.demowebshop.utility.Listener_Implementation;
@Listeners(Listener_Implementation.class)
public class Login_test extends BaseClass {
@Test(groups = {"Smoke","Regression"})
	public void loginValidUser() throws FileNotFoundException, IOException{
		 WelcomePage wp=new WelcomePage(driver);
		LoginPage lp=new LoginPage(driver);

		wp.clickOnLoginLink();
		lp.loginUser(mail, password);
		Assert.assertTrue(wp.getHomeLink().isDisplayed());
        Reporter.log("Test case pass",true);
     
	}

}