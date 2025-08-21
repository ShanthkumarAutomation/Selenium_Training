package com.WebOrders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HiddenObject_Example {
	@Test
	public void HiddenObject()
	{
		  WebDriverManager.chromedriver().setup();
	      WebDriver driver = new ChromeDriver();
	      driver.get("https://www.letskodeit.com/practice");
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	      // identify element and click
	      driver.findElement(By.id("hide-textbox")).click();
	      // Javascript executor class with executeScript method
	      JavascriptExecutor j = (JavascriptExecutor) driver;
	      // identify element and set value
	      j.executeScript ("document.getElementById('displayed-text').value='Selenium';");
	      String s = (String) j.executeScript("return document.getElementById('displayed-text').value");
	      System.out.print("Value entered in hidden field: " +s);
	      //driver.close();
	}
}
