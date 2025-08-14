package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CulturePage {

	public static WebElement getCultureHeading(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_2\"]/div/div/h1"));
	}

	public static WebElement clickOurworkButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-1427\"]/a"));
	}

}
