package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InvestorsPage {

	public static WebElement getInvestorsHeading(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_2\"]/div/div/h2"));
	}

	public static WebElement clickContactButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1984\"]/a"));
	}

	public static WebElement getContactHeading(WebDriver driver) {
		return driver.findElement(By.tagName("h1"));
	}

}
