package com.qa.webportal.utilities;

public class Stringutils {
	
	public static String generateEmailId() {
		String email = "nag" +Math.random()+ "@gmail.com";
		return email;
	}

}
