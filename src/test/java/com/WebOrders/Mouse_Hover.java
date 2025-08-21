package com.WebOrders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Mouse_Hover {
	@Test
	public void MouseHoverDemoWebShop() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		// create Edge instance and maximize it
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get( "https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
        
		WebElement computer = driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Computers']"));
		Actions action = new Actions(driver);
        action.moveToElement(computer).perform();
        //driver.findElementById("signInBtn").click();
        //Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Desktops']")).click();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//h1[normalize-space()='Desktops']")).isDisplayed();
		Thread.sleep(2000);
		driver.quit();
	}
}
