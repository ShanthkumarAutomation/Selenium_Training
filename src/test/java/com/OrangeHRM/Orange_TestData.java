package com.OrangeHRM;

import org.testng.annotations.DataProvider;

import com.WebOrders.ReadExcel;

public class Orange_TestData {

	@DataProvider(name = "Orange_LoginAll_TCs")
	public Object[][] getLogin_All_TCs_Scenarios() {
		// Multidimensional Object
		// 3X3 or 4X3 or 4X5
		return new Object[][] {

				{"Admin", "admin123","Logout" },
				{"Admin1", "admin123","Invalid credentials" },
				{"Admin", "admin1","Invalid credentials" },
				{"", "admin123","Required" },
				{"Admin", "","Required" }
				};

	}
	
	
	//-------------------------------------------- This is to read Excel Data------------

		@DataProvider(name = "OrangeHRMLoginExcelData")
		public Object[][] ReadDataFromExcel() throws Exception{
			ReadExcel excel = new ReadExcel();
			//BaseClass excel = new BaseClass();
			String RelativePath = System.getProperty("user.dir");
			//Object[][] testObjArray = excel.getExcelData("C:\\Training_Scripts\\Selenium Training Data\\workspace\\Maven_Selenium_WebDriver_4\\TestDataFile\\WebOrder_Login_TestData.xls","AddUsers");
			Object[][] testObjArray = excel.getExcelData(RelativePath+"\\TestDataFile\\OrangeHRM_TestData.xlsx","Login");
			//System.out.println(testObjArray);
			return testObjArray;

		}

	
}
