package com.qa.webporal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.webportal.utilities.Appconstants;
import com.qa.webportal.utilities.Elementutils;

public class Registrationpage {
	
	private WebDriver driver;
	private Elementutils el;
	
	
	
	public Registrationpage(WebDriver driver) {
		this.driver = driver;
		el = new Elementutils(driver);
		
	}
	
	private final By firstElementName = By.xpath("//input[@name='firstname']");
	private final By lastElementName =By.xpath("//input[@name='lastname']");
	private final By emailElement= By.xpath("//input[@name='email']");
	private final By telephoneElement = By.xpath("//input[@name='telephone']");
	private final By passwordElement = By.xpath("//input[@name='password']");
	private final By confirmPassElement = By.xpath("//input[@name='confirm']");
	private final By subscribeYesElement = By.xpath("(//input[@name='newsletter'])[position()=last()-1]");
	private final By subscribeNoElement = By.xpath("(//input[@name='newsletter'])[position()=last()]");
	private final By privacyPolicyElement = By.xpath("//input[@name='agree']");
	private final By continueElement = By.xpath("//input[@value='Continue']");
	
	private final By successMsg = By.tagName("h1");
	
	private final By logoutElement = By.xpath("(//a[text()='Logout'])[2]");
	private final By registetLinkElement = By.xpath("(//a[text()='Register'])[2]");
	
	public boolean doRegister(String first, String last, String email, String phone, String pass, String subscribe) {
		
		el.doSendKeys(firstElementName, first);
		el.doSendKeys(lastElementName, last);
		el.doSendKeys(emailElement, email);
		el.doSendKeys(telephoneElement, phone);
		el.doSendKeys(passwordElement, pass);
		el.doSendKeys(confirmPassElement, pass);
		
		if(subscribe.equalsIgnoreCase("yes")) {
			el.doClick(subscribeYesElement);
		}
		else if(subscribe.equalsIgnoreCase("no")) {
			el.doClick(subscribeNoElement);
		}
		
		el.doClick(privacyPolicyElement);
		el.doClick(continueElement);
		
		String succsMsgText=el.waitForElementPresence(successMsg, Appconstants.DEFAULT_SHORTWAIT_TIME).getText();
		  System.out.println("User Registraton success message is:" +succsMsgText);
		  
		  el.doClick(logoutElement);
		  el.doClick(registetLinkElement);
	  
		  if(succsMsgText.equals(Appconstants.USER_REGISTRATION_SUCCESS_MSG)) {
			  return true;
		  }
		  else {
			  return false;
		  }
		  
	
	
		
		
	}

}
