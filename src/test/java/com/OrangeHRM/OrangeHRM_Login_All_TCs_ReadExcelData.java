package com.OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrangeHRM_Login_All_TCs_ReadExcelData {
WebDriver driver;
	
	@Test(dataProvider="OrangeHRMLoginExcelData",dataProviderClass=Orange_TestData.class)
	public void login_to_app(String uname, String pass, String Exp_Result) throws InterruptedException {
		//Thread.sleep(3000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys(uname);
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys(pass);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		//Thread.sleep(3000);
		// Logic to decide or take the call
		if(Exp_Result.equalsIgnoreCase("Logout"))
		{
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		  driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		 // Thread.sleep(3000);
		 
		  WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
		  System.out.println(element.getText());
		
		  String Act_Msg = driver.findElement(By.linkText("Logout")).getText();
		  Assert.assertEquals(Act_Msg, Exp_Result);
		//  driver.findElement(By.linkText("Logout")).click();
		  element.click();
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
