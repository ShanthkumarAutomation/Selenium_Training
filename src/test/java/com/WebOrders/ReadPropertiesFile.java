package com.WebOrders;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class ReadPropertiesFile {
	@Test
	public static void Flight_Login() throws IOException {
		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new EdgeDriver();
		//----Reading Object Repository File
		File file = new File(System.getProperty("user.dir")+"\\src\\test\\java\\pk_ResourceFile\\ObjectRepository.properties");
		FileInputStream fileInput = new FileInputStream(file);
		Properties prop = new Properties();
		prop.load(fileInput);
		//------------------------------------------
		driver.get(prop.getProperty("Web_URL"));
		driver.manage().window().maximize();
		driver.findElement(By.id(prop.getProperty("id_UserName"))).sendKeys("Tester");
		driver.findElement(By.id(prop.getProperty("id_UserPass"))).sendKeys("test");
		driver.findElement(By.id(prop.getProperty("id_Login"))).click();
		driver.quit();
	}
}
