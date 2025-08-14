package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class UniversityPage {

	public static WebElement getUniversityPagetitle(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_2\"]/div/div[1]/h2"));
	}

	public static WebElement getUniversityPartners(WebDriver driver) {
		return driver.findElement(By.xpath("//p[contains(text(),'FDM has over 90 partnerships with university caree')]"));
	}

	public static WebElement getUniversities(WebDriver driver) {
		return driver.findElement(By.xpath("//p[contains(text(),'We recruit from 480+ universities')]"));
	}

	public static WebElement clcikLeftButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_2\"]/div/div[2]/div/button[1]"));
	}

	public static WebElement getClientNumber(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"slick-slide01\"]/p"));
	}

	public static WebElement clickBrochureButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_1\"]/div/div/div/div/a"));
	}

	public static WebElement clickFlagButton(WebDriver driver) {
		return driver.findElement(By.className("fdm-location-selector-toggle"));
	}

	public static WebElement dispElementList(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"fdm-location-selector\"]/ul"));
	}

	public static WebElement clickDeutshButton(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"fdm-location-selector\"]/ul/li[4]/a"));
	}

	public static WebElement checkDeutschPageHeading(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_2\"]/div/div/h1"));
	}
}
