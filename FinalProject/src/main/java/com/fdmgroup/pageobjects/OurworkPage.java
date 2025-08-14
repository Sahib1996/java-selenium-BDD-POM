package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OurworkPage {

	public static WebElement getOurworkHeading(WebDriver driver) {
		return driver.findElement(By.tagName("h2"));
	}

	public static WebElement clickServicesButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1428\"]/a"));
	}

	public static WebElement clickUniversitiesButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1455\"]/a"));
	}

	

}
