package com.WebOrders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class KeyBoardExample {
	@Test
	public void moveByOffset() throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
 
        WebElement text = driver.findElement(By.name("q"));
   
        Actions make  = new Actions(driver);
        	
        Action keyboardEvents = make.keyDown(text, Keys.SHIFT).sendKeys("Selenium Webdriver Java")
       .keyUp(text, Keys.SHIFT).doubleClick().contextClick().build();
       keyboardEvents.perform();
      
}
}
