package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ContactPage {

	public static WebElement getContactHeading(WebDriver driver) {
		return driver.findElement(By.tagName("h1"));
	}

	public static WebElement enterDepartment(WebDriver driver) {
		return driver.findElement(By.id("department"));
		
	}

	public static WebElement fillFirstName(WebDriver driver) {
		return driver.findElement(By.id("firstname"));
	}

	public static WebElement fillLastName(WebDriver driver) {
		return driver.findElement(By.id("lastname"));
	}
	
	public static WebElement fillEmail(WebDriver driver) {
		return driver.findElement(By.id("email"));
	}
	
	public static WebElement fillPhoneNumber(WebDriver driver) {
		return driver.findElement(By.id("contact"));
	}

	public static WebElement fillMessage(WebDriver driver) {
		return driver.findElement(By.id("message"));
	}

	public static WebElement ClickSubmitButton(WebDriver driver) {
		return driver.findElement(By.className("submit"));
	}

}
