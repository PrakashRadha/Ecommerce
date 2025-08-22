package com.testng;

import org.testng.annotations.Test;

public class PriorityDemo {

	@Test(priority = -2)
	public void openApplication() {
		System.out.println("Open the application");
	}
	
	@Test(priority = 0)
	public void loginWithCredentials() {
		System.out.println("User logged in the application with valid credentials");
	}
	
	@Test(priority = 5)
	public void closeTheAppInPriority() {
		System.out.println("Closing the application");
	}
}
