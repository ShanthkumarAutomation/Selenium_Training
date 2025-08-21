package com.WebOrders;

import java.sql.SQLException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ReadDataFromDataBase_WebOrder_Login extends BaseClass{
	EdgeDriver driver;

	@BeforeTest
	public void pre_condition() {
		//WebDriverManager.chromedriver().setup();
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("http://secure.smartbearsoftware.com/samples/TestComplete11/WebOrders/Login.aspx");
	}

	@Test
	public void ConnectSQLDB_With_LoginApp() throws ClassNotFoundException, SQLException, InterruptedException,
			InstantiationException, IllegalAccessException {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String SQLQuery = "select * from login";
		ArrayList<String> sqlData = ConnectMySQLDatabase("jdbc:mysql://localhost:3306/weborder_db", "root", "root",SQLQuery);
		//System.out.println("SQL Data from DB Example Class : " + sqlData + "\n Array List Size : " + sqlData.size());

		for (String sqlValues : sqlData) {
			//System.out.println(sqlValues + " split : 0\t" + sqlValues.split("~")[0]);
			//System.out.println(sqlValues + " split : 1\t" + sqlValues.split("~")[1]);
			String uname = sqlValues.split("~")[0];
			String upass = sqlValues.split("~")[1];
			// String expresult=sqlValues.split("~")[1];

			driver.findElement(By.xpath("//input[@name='ctl00$MainContent$username']")).sendKeys(uname);
			driver.findElement(By.xpath("//input[@name='ctl00$MainContent$password']")).sendKeys(upass);
			driver.findElement(By.cssSelector("input[name='ctl00$MainContent$login_button']")).click();
			driver.findElement(By.linkText("Logout")).isDisplayed();
			driver.findElement(By.xpath("//h2[normalize-space()='List of All Orders']")).isDisplayed();
			driver.findElement(By.linkText("Logout")).click();

		}

	}

	@AfterTest
	public void CloseApp() throws Exception {

		driver.quit();
	}
}
