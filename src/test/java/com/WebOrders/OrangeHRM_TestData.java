package com.WebOrders;

import org.testng.annotations.DataProvider;

public class OrangeHRM_TestData {

	@DataProvider(name ="OrangeHRM_LoginAll_TCs")
	public Object[][] getLogin_All_TCs_Scenarios() {
		// Multidimensional Object
		// 3X3 or 4X3 or 4X5
		return new Object[][] {

				{"Admin", "admin123","Upgrade"},
				{"Admin1", "admin123","Invalid credentials"},
				{"Admin", "admin1234","Invalid credentials"},
				};

	}

}
