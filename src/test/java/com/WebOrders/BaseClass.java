package com.WebOrders;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	// Below method/Function will help to connect with MySQL DB
		// Connection objectmy
		static Connection con = null;
		// Statement object
		private static Statement stmt;
		// Constant for Database URL
		/*
		 * public static String DB_URL = "jdbc:mysql://localhost:3306/orangehrm"; //
		 * Constant for Database Username public static String DB_USER = "root"; //
		 * Constant for Database Password public static String DB_PASSWORD = "root";
		 */

		public ArrayList<String> ConnectMySQLDatabase(String DB_URL, String DB_USER, String DB_PASSWORD, String SQLQuery)
				throws InstantiationException, IllegalAccessException, ClassNotFoundException, SQLException {

			// String[][] arrayDBData = null;
			// Make the database connection
			String dbClass = "com.mysql.cj.jdbc.Driver";
			// String dbClass = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
			Class.forName(dbClass);
			// Get connection to DB
			con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
			// Statement object to send the SQL statement to the Database
			stmt = con.createStatement();

			String query = SQLQuery;
			// Get the contents of userinfo table from DB
			ResultSet res = stmt.executeQuery(query);
			// Print the result untill all the records are printed
			// res.next() returns true if there is any next record else returns
			// false

			ArrayList<String> sqlData = new ArrayList<String>();
			while (res.next()) {
				// System.out.print("\t" + res.getString("uname"));
				// System.out.println("\t" + res.getString("upass"));
				sqlData.add(res.getString("uname") + "~" + res.getString("pass"));
				// Adminadmin123
				//Testertest = Tester~test
			}

			// Close DB connection
			if (con != null) {
				con.close();
			}
			return sqlData;
		}
	
	
		
////////Cross browser testing//////		
		static WebDriver driver;

		public static WebDriver crossBrowserTesting(String browser) throws Exception {
			if (browser.equalsIgnoreCase("firefox")) {
				// WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			} else if (browser.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			} else if (browser.equalsIgnoreCase("edge")) {
				// WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
			} else {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			}
			return driver;
		}
		
		
	
		
		
//Capture Screen shot 		
		static String filePath = System.getProperty("user.dir");

		static String filepath_failure = filePath + "\\Screenshot_Failure";
		static String filePath_Success = filePath + "\\Screenshot_Success";

		
		public static String CaptureScreenShot(ITestResult result,WebDriver driver) throws IOException {
			if (ITestResult.FAILURE == result.getStatus()) {
				File Browserscreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				// FileUtils.copyFile(Browserscreenshot, new
				// File(Relativepath_failure+"\\Login.png"));
				FileUtils.copyFile(Browserscreenshot,
						new File(filepath_failure + "\\" + result.getName() + "_" + System.currentTimeMillis() + ".png"));
			} else if (ITestResult.SUCCESS == result.getStatus()) {
				File Browserscreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				// FileUtils.copyFile(Browserscreenshot, new
				// File(filePath_Success+"\\Login.png"));
				FileUtils.copyFile(Browserscreenshot,
						new File(filePath_Success + "\\" + result.getName() + "_" + System.nanoTime() + ".png"));
			}
			return Relativepath_failure;
		}	
		
		
		
		      // String filePath_failure = "D:\\F Drive\\Selenium Training
				//static String filePath = System.getProperty("user.dir");

				static String Relativepath_failure = filePath + "\\Screenshot_Failure";
				static String Relativepath_success = filePath + "\\Screenshot_Success";
				
				public static String getScreenshotfailure(WebDriver driver, String screenshotName) throws Exception {
					String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
					TakesScreenshot ts = (TakesScreenshot) driver;
					File source = ts.getScreenshotAs(OutputType.FILE);
			                //after execution, you could see a folder "FailedTestsScreenshots" under src folder
					String destination = Relativepath_failure + "//"+screenshotName+dateName+".png";
					File finalDestination = new File(destination);
					FileUtils.copyFile(source, finalDestination);
					return destination;
				}
				
				public static String getScreenshotSuccess(WebDriver driver, String screenshotName) throws Exception {
					String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
					TakesScreenshot ts = (TakesScreenshot) driver;
					File source = ts.getScreenshotAs(OutputType.FILE);
			                //after execution, you could see a folder "FailedTestsScreenshots" under src folder
					String destination = Relativepath_success + "//"+screenshotName+dateName+".png";
					File finalDestination = new File(destination);
					FileUtils.copyFile(source, finalDestination);
					return destination;
				}

				// Method to create report.
//				public static ExtentSparkReporter htmlreporter;
//				public static ExtentReports extent;
//				public static ExtentTest test;

				static ExtentSparkReporter htmlreporter;
				public static ExtentReports extent;
				public static ExtentTest test;

				public static void CreateExtentReport(String ReportName, String Browser) {
					String reportDirectory = "./ExtentReport/";
					File reportDir = new File(reportDirectory);
					if (!reportDir.exists()) {
						reportDir.mkdir();
						System.out.println("Created directory: " + reportDirectory);
					}

					String reportPath = reportDirectory + ReportName;
					htmlreporter = new ExtentSparkReporter(reportPath);
					extent = new ExtentReports();
					extent.attachReporter(htmlreporter);

					extent.setSystemInfo("OS", System.getProperty("os.name"));
					extent.setSystemInfo("Browser", Browser);
					extent.setSystemInfo("QA Name", "Shanth");
					htmlreporter.config().setDocumentTitle("Regression Test");
					htmlreporter.config().setReportName(ReportName);
					htmlreporter.config().setTheme(Theme.DARK);
					htmlreporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

					System.out.println("Extent Report created at: " + reportPath);
				}


				/*
				 * public void getResult(ITestResult result) throws Exception { if
				 * (result.getStatus() == ITestResult.FAILURE) { test.log(Status.FAIL,
				 * MarkupHelper.createLabel(result.getName() + " FAILED ", ExtentColor.RED));
				 * test.fail(result.getThrowable()); String screenshotPath =
				 * getScreenhot(driver, result.getName()); // To add it in the extent report
				 * test.addScreenCaptureFromPath(screenshotPath);// This is for Screenshot
				 * 
				 * } else if (result.getStatus() == ITestResult.SUCCESS) { test.log(Status.PASS,
				 * MarkupHelper.createLabel(result.getName() + " PASSED ", ExtentColor.GREEN));
				 * } else { test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() +
				 * " SKIPPED ", ExtentColor.ORANGE)); test.skip(result.getThrowable()); } }
				 */

}


