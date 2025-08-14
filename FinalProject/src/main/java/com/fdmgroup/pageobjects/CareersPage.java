package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CareersPage {

	public static WebElement getCareersHeading(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div/h2"));
	}

	public static WebElement clickInvestorsButton(WebDriver driver) {
		return driver.findElement(By.id("//*[@id=\"menu-item-1426\"]/a"));
	}

}
