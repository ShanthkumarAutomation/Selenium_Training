package com.WebOrders;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Scroll_To_Privacy_Policy {
	WebDriver driver;
	@Test(priority=1)
	public void ScrollToPrivacyPolicy() throws InterruptedException {
	    driver = new EdgeDriver();
	    driver.manage().window().maximize();
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    driver.get("https://www.flipkart.com/");
	    Thread.sleep(3000);

	    // Scroll to Privacy Policy link in footer
	    WebElement element = driver.findElement(By.linkText("Privacy"));
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	    Thread.sleep(2000);

	    element.click();  // Verify link works
	    Thread.sleep(3000);

	    driver.quit();
	}
	
	@Test(priority=2)
	public void ScrollToCareers() throws InterruptedException {
	    driver = new EdgeDriver();
	    driver.manage().window().maximize();
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    driver.get("https://www.linkedin.com/");
	    Thread.sleep(3000);

	    // Footer element "Careers"
	    WebElement careersLink = driver.findElement(By.xpath("//a[normalize-space()='Careers']"));
	    js.executeScript("arguments[0].scrollIntoView(true);", careersLink);
	    Thread.sleep(2000);

	    careersLink.click();
	    Thread.sleep(3000);

	    driver.quit();
	}

}
