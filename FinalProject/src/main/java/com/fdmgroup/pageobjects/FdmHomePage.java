package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FdmHomePage {
	public static WebElement getSignIn(WebDriver driver) {
		return driver.findElement(By.id("navigation"));
	}

	public static WebElement ClickContactButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1984\"]/a"));
	}

	public static WebElement clickCultureButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1425\"]/a"));
	}

	public static WebElement HoverWorkButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1427\"]/a"));
	}

}
