package com.qa.webportal.tests;

import org.testng.annotations.Test;

import com.qa.webportal.base.BaseTest;

public class Loginpagetest extends BaseTest {
	
	@Test
	public void dologinTest() {
		loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		
	}

}
