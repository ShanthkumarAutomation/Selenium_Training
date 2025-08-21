package com.WebOrders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.node.BooleanNode;

public class OrangeHRM_Login_DataDrivenTest {
WebDriver driver;
	
	@Test(dataProvider="OrangeHRM_LoginAll_TCs", priority=1, dataProviderClass = OrangeHRM_TestData.class)
	
	public void login_to_app(String uname, String pass, String Exp_Result) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(pass);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(2000);
		boolean data=driver.findElement(By.linkText("Upgrade")).isDisplayed();
		Thread.sleep(1000);
	//	driver.findElement(By.xpath("//h6[normalize-space()='User Management']")).isDisplayed();
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		
		// Logic to decide or take the call
		/*
		 * if(Exp_Result.equalsIgnoreCase("Upgrade")) { String Act_Msg =
		 * driver.findElement(By.xpath("//a[text()='Logout']")).getText();
		 * Assert.assertEquals(Act_Msg, Exp_Result);
		 * driver.findElement(By.xpath("//a[text()='Logout']")).click(); } else { String
		 * Act_Error_Msg =
		 * driver.findElement(By.id("ctl00_MainContent_status")).getText();
		 * Assert.assertEquals(Act_Error_Msg, Exp_Result); }
		 * 
		 * 
		 * 
		 */

	}
	@BeforeTest
	public void pre_condition() {
		//WebDriverManager.chromedriver().setup();
		//EdgeOptions options=new EdgeOptions();
		//options.addArguments("headless");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@AfterTest
	public void post_condition() {
		
		driver.close();
	}
	
}
