package com.qa.webportal.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.webportal.base.BaseTest;
import com.qa.webportal.utilities.Excelutils;
import com.qa.webportal.utilities.Stringutils;

public class RegistrationpageTest extends BaseTest {
	
	
	@BeforeClass
	public void registerSetUp() {
		registerpage=loginpage.doClickRegister();
		
	}
	
	@DataProvider
	public Object[][] getExcelSheet() {
		Object obj[][]= null;
		  obj=Excelutils.excelRegistration("registration_sheet");
		  return obj;
	}
	
	
	@Test(dataProvider = "getExcelSheet")
	public void registerTest(String fname, String lname, String pNumber, String pword, String sYesNo) {
		boolean flag=registerpage.doRegister(fname,lname,Stringutils.generateEmailId(),pNumber,pword,sYesNo);
		Assert.assertTrue(flag);
	}

}
