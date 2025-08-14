package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ServicesPage {

	public static WebElement getServicesHeading(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_2\"]/div/div/h1"));
	}

	public static WebElement clickInvestorsButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"menu-item-26384\"]/a"));

	}

//	public static WebElement clickCareersButton(WebDriver driver) {
//		return driver.findElement(By.xpath("//*[@id=\"menu-item-26384\"]/a"));
//	}

}
