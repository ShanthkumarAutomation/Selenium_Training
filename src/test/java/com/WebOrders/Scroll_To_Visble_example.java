package com.WebOrders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_To_Visble_example {

	ChromeDriver driver;
//    @Test
//    public void ByVisibleElement() throws InterruptedException {
//	    WebDriverManager.chromedriver().setup();
//	    driver = new ChromeDriver();
//      //JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		driver.get( "https://www.shutterfly.com/");
//		Thread.sleep(6000);
//		driver.findElement(By.className("boxclose")).click();
//		Thread.sleep(6000);
//		WebElement Element = driver.findElement(By.linkText("Order Status"));
//        //This will scroll the page till the element is found		
//	     //js.executeScript("arguments[0].scrollIntoView();", Element);
//	      Element.click();
//    }
    
//    @Test
//    public void ScrollToElement() throws InterruptedException {
//	    WebDriverManager.chromedriver().setup();
//	    driver = new ChromeDriver();
//	    driver.manage().window().maximize();
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		driver.get( "https://www.shutterfly.com/t/photo-mugs/");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		//driver.findElement(By.className("boxclose")).click();
//		//Thread.sleep(6000);
//		//driver.findElement(By.xpath("//span[normalize-space()='OKAY']")).click();
//		WebElement Element = driver.findElement(By.xpath("//div[normalize-space()='Soft Plaid Frame']"));
//        //This will scroll the page till the element is found		
//	    js.executeScript("arguments[0].scrollIntoView();", Element);
//	    Element.click();
//    }
	
    @Test
    public void ScrollToElement_withFrame() throws InterruptedException {
	    WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    JavascriptExecutor js = (JavascriptExecutor) driver;

		driver.get( "https://www.letskodeit.com/practice");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//driver.findElement(By.className("boxclose")).click();
		//Thread.sleep(6000);
		driver.switchTo().frame("iframe-name");
		 //This will scroll the web page till end.		
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		//driver.findElement(By.xpath("//span[normalize-space()='OKAY']")).click();
		WebElement Element = driver.findElement(By.xpath("//h4[text()='Learn Python 3 from scratch']"));
        //This will scroll the page till the element is found		
	    js.executeScript("arguments[0].scrollIntoView();", Element);
	    Element.click();
    }
}
