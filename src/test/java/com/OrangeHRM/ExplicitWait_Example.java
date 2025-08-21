package com.OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ExplicitWait_Example {
	WebDriver driver;

	@BeforeTest
	public void LaunchBrowser() throws InterruptedException {
		//WebDriverManager.chromedriver().setup();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		//Thread.sleep(5000);
	}

	@Test
	public void Explicit_Wait()

	{
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		// -----------------ImplicitWait Example-------------
	
		/* driver.findElement(By.xpath("//a[contains(text(),'Welcome')]")).click(); 
		 driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		 driver.findElement(By.linkText("Logout")).click();
		 driver.findElement(By.id("logInPanelHeading")).isDisplayed();*/
//		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
//		WebElement element = driver.findElement(By.linkText("Logout"));
//		//System.out.println(element.getText());
//		element.click();

//		// ----------------ExplicitWait Example--------------
//		//@SuppressWarnings("deprecation")
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Logout")));
		System.out.println(element.getText());
		element.click();

	}

	@AfterTest
	public void CloseBrowser() {
		driver.quit();
	}
}
