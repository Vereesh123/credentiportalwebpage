package com.qa.webportal.driverfactory;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Optionmanager {
	private WebDriver dirver;
	private ChromeOptions ch;
	private EdgeOptions ed;
	private FirefoxOptions fo;
	private Properties prop;
	
	public Optionmanager(Properties prop) {
		this.prop= prop;
	}
	
	public ChromeOptions getChromeOptions() {
		ch = new ChromeOptions();
		
		if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
			System.out.println("Launch the browser in incognito mode!");
			ch.addArguments("--incognito");
		}
		else if(Boolean.parseBoolean(prop.getProperty("headless"))) {
			System.out.println("Launch the browser in headless mode");
			ch.addArguments("--headless");
		}
		return ch;
	}
	
	public EdgeOptions getEdgeOptions() {
		ed = new EdgeOptions();
		if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
			System.out.println("Launch the browser in incognito mode!");
			ed.addArguments("--incognito");
		}
		else if(Boolean.parseBoolean(prop.getProperty("headless"))) {
			System.out.println("Launch the browser in headless mode");
			ed.addArguments("--headless");
		}
		return ed;
		
	}
	
	public FirefoxOptions getFirefoxOptions() {
		 fo = new FirefoxOptions();
		 if(Boolean.parseBoolean(prop.getProperty("incognito"))) {
				System.out.println("Launch the browser in incognito mode!");
				fo.addArguments("--incognito");
			}
			else if(Boolean.parseBoolean(prop.getProperty("headless"))) {
				System.out.println("Launch the browser in headless mode");
				fo.addArguments("--headless");
			}
		 return fo;
	}
	
	
	

}
