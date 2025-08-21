package com.WebOrders;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WebTable_sorting_column_Example {
	 WebDriver driver;
	    WebDriverWait wait;
	    String filePath = System.getProperty("user.dir");
	    String filepath_failure = filePath + "\\Screenshot_Failure";
	    String filePath_Success = filePath + "\\Screenshot_Success";

	    @BeforeClass
	    public void setUp() {
	        driver = new EdgeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        driver.get("https://datatables.net/examples/data_sources/server_side");
	    }

	    @Test()
	    public void verifySort() {
	        By sortColumn = By.xpath("//table[@id='example']/thead/tr/th[1]");

	        // Wait for element to be clickable
	        WebElement columnHeader = wait.until(ExpectedConditions.elementToBeClickable(sortColumn));

	        // Scroll into view to avoid intercept issue
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", columnHeader);

	        // Extra: small pause to ensure UI is stable
	        try {
	            Thread.sleep(500);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        // Click with Actions (avoids some intercept issues)
	        new Actions(driver).moveToElement(columnHeader).click().perform();

	        // Verify sorting - example: check "aria-sort" attribute
	        String sortOrder = columnHeader.getAttribute("aria-sort");
	        Assert.assertTrue(sortOrder.equalsIgnoreCase("ascending") || sortOrder.equalsIgnoreCase("descending"),
	                "Sorting did not work as expected");
	    }

	    @AfterMethod
	    public void captureScreenshot(ITestResult result) {
	        if (result.getStatus() == ITestResult.FAILURE) {
	            takeScreenshot(result.getName(), filepath_failure);
	        } else if (result.getStatus() == ITestResult.SUCCESS) {
	            takeScreenshot(result.getName(), filePath_Success);
	        }
	    }

	    public void takeScreenshot(String testName, String folderPath) {
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        File dest = new File(folderPath + "\\" + testName + ".png");
	        try {
	            FileUtils.copyFile(src, dest);
	            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
}
