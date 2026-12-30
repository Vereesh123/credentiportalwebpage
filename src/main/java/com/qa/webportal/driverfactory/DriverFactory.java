package com.qa.webportal.driverfactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory {
	
	private WebDriver driver;
	private Properties prop;
	private Optionmanager opmanager;
	    public static final ThreadLocal<WebDriver>tlDriver = new ThreadLocal<WebDriver>();
	
	public WebDriver initDriver(Properties prop) {
		opmanager= new Optionmanager(prop);
		System.out.println("Launching the webaplication in this browser");
		    String launchBrowser= prop.getProperty("browser");
		
		switch (launchBrowser.toLowerCase().trim()) {
		case "chrome":
			//driver= new ChromeDriver();
			tlDriver.set(new ChromeDriver(opmanager.getChromeOptions()));
			System.out.println("Launch the application in chrome Browser:" +launchBrowser);
			break;
		case "edge":
			//driver= new EdgeDriver();
			tlDriver.set(new EdgeDriver(opmanager.getEdgeOptions()));
			System.out.println("Launch the application in edge Browser:" +launchBrowser);
			break;
		case "firefox":
			//driver= new FirefoxDriver();
			tlDriver.set(new FirefoxDriver(opmanager.getFirefoxOptions()));
			System.out.println("Launch the application in firefox Browser:" +launchBrowser);
			break;
		case "safari":
			//driver= new SafariDriver();
			tlDriver.set(new SafariDriver());
			System.out.println("Launch the application in safari Browser:" +launchBrowser);
			break;
			

		default:
			System.out.println("Provide browsers are invalid!!");
			break;
		}
		getDriver().get(prop.getProperty("url"));
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		return getDriver();
		
	}

	
	public Properties initProp() {
		prop = new Properties();
		
		
	try {
		FileInputStream fis = new FileInputStream("src/test/resources/configdata/config.properties");
		
		  prop.load(fis);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
		
	}
	
	public static WebDriver getDriver() {
		return tlDriver.get();
		
	}
}
