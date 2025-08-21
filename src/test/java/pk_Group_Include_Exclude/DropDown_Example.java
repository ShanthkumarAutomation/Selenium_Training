package pk_Group_Include_Exclude;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDown_Example {
	ChromeDriver driver;
	@BeforeTest
	public void LaunchBrowser()
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	@Test(priority=1)
	// This is for Sign On Functionality
	public void DropDown() throws InterruptedException

	{
		
		//Enter all the mandatory Fields
		Select SelectPass = new Select(driver.findElement(By.id("country")));
		//SelectPass.selectByValue("1");
		SelectPass.selectByVisibleText("Japan");
		
	}
	
	@Test(priority=2)
	// This is for Sign On Functionality
	public void ListBox() throws InterruptedException

	{
		
		//Enter all the mandatory Fields
		Select SelectPass = new Select(driver.findElement(By.id("colors")));
		SelectPass.selectByValue("red");
		SelectPass.selectByVisibleText("Yellow");
		
	}
	@AfterTest
	public void CloseBrowser()
	{
		//driver.quit();
	}
}
