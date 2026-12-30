package com.qa.webportal.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.qa.webporal.pages.Loginpage;
import com.qa.webporal.pages.Registrationpage;
import com.qa.webportal.driverfactory.DriverFactory;

public class BaseTest {
	
	public WebDriver driver;
	public DriverFactory driverFactory;
	public Loginpage loginpage;
	public Properties prop;
	public Registrationpage registerpage;
	
	@Parameters({"browser"})
	@BeforeTest
	public void setUp(@Optional("chrome")String browserName) {
		driverFactory = new DriverFactory();
		prop=driverFactory.initProp();
		if(browserName != null) {
			prop.setProperty("browser", browserName);
		}
		driver=driverFactory.initDriver(prop);
	    loginpage = new Loginpage(driver);
	}

}
