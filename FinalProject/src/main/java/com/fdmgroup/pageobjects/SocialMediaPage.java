package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SocialMediaPage {
	
	public static WebElement FacebookButtonDisplay(WebDriver driver) {
		return driver.findElement(By.className("link-fb"));
	}

	public static WebElement TwitterButtonDisplay(WebDriver driver) {
		return driver.findElement(By.className("link-twitter"));
	}

	public static WebElement InstagramButtonDisplay(WebDriver driver) {
		return driver.findElement(By.className("link-insta"));
	}

	public static WebElement YouTubeButtonDisplay(WebDriver driver) {
		return driver.findElement(By.className("link-yt"));
	}

	public static WebElement LinkedinButtonDisplay(WebDriver driver) {
		return driver.findElement(By.className("link-in"));
	}

}
