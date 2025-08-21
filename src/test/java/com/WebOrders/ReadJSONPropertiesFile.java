package com.WebOrders;



import java.io.FileReader;
import java.io.IOException;
import java.text.ParseException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;



public class ReadJSONPropertiesFile {

	@Test
	public static void Flight_Login() throws IOException, ParseException, Exception {
		//WebDriverManager.chromedriver().setup();
		WebDriver driver = new EdgeDriver();

		//Creating a JSON parser Object
		JSONParser jsonparser = new JSONParser();
		//Parsing the content of the JSON file
		JSONObject jsonobj = (JSONObject)jsonparser.parse(new FileReader(System.getProperty("user.dir")+"\\src\\test\\java\\pk_ResourceFile\\ObjectRepository.json"));
		//Reading data from the JSON file
		String url=(String) jsonobj.get("Web_URL");
		String uname=(String) jsonobj.get("id_UserName");
		String upass=(String) jsonobj.get("id_UserPass");
		String btnLogin=(String) jsonobj.get("id_Login");

		driver.get(url);
		driver.manage().window().maximize();
		driver.findElement(By.id(uname)).sendKeys("Tester");
		driver.findElement(By.id(upass)).sendKeys("test");
		driver.findElement(By.id(btnLogin)).click();
		driver.quit();
	}
}
