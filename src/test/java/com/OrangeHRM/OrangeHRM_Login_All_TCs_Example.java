package com.OrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrangeHRM_Login_All_TCs_Example {
WebDriver driver;
	
	@Test(dataProvider="Orange_LoginAll_TCs",dataProviderClass=Orange_TestData.class)
	public void login_to_app(String uname, String pass, String Exp_Result) throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys(uname);
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys(pass);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(3000);
		// Logic to decide or take the call
		if(Exp_Result.equalsIgnoreCase("Logout"))
		{
		  driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		  Thread.sleep(3000);
		  String Act_Msg = driver.findElement(By.linkText("Logout")).getText();
		  Assert.assertEquals(Act_Msg, Exp_Result);
		  driver.findElement(By.linkText("Logout")).click();
		}
		else if (Exp_Result.equalsIgnoreCase("Required"))
		{
			String Act_Msg = driver.findElement(By.xpath("//span[normalize-space()='Required']")).getText();
			Assert.assertEquals(Act_Msg, Exp_Result);
		}
		else
		{
			String Act_Error_Msg = driver.findElement(By.xpath("//p[normalize-space()='Invalid credentials']")).getText();
			Assert.assertEquals(Act_Error_Msg, Exp_Result);
		}

	}
	@BeforeMethod
	public void pre_condition() throws InterruptedException {
		//WebDriverManager.chromedriver().setup();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	@AfterMethod
	public void post_condition() {
		
		driver.close();
	}



}
