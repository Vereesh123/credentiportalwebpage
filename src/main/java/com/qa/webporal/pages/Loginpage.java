package com.qa.webporal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.webportal.utilities.Appconstants;
import com.qa.webportal.utilities.Elementutils;

public class Loginpage {
	
	private WebDriver driver;
	private Elementutils el;
	
	
	public Loginpage(WebDriver driver) {
		this.driver= driver;
		el = new Elementutils(driver);     
	}
	
	private final By EmailElement = By.xpath("//input[@name='email']");
	private final By passwordElement = By.xpath("//input[@name='password']");
	private final By loginElement = By.xpath("//input[@value='Login']");
	private final By registerElement = By.xpath("(//a[text()='Register'])[position()=2]");
	
	
	public void doLogin(String user, String pass) {
		  el.waitForElementVisibility(EmailElement, Appconstants.DEFAULT_SHORTWAIT_TIME)
		  .sendKeys(user);
		  el.waitForElementPresence(passwordElement, Appconstants.DEFAULT_SHORTWAIT_TIME)
		  .sendKeys(pass);
		  el.doClick(loginElement);
	}
	
	public Registrationpage doClickRegister() {
//		el.doClick(registerElement);
		el.waitForElementPresence(registerElement, Appconstants.DEFAULT_SHORTWAIT_TIME).click();
		return new Registrationpage(driver);
		
	}

}
