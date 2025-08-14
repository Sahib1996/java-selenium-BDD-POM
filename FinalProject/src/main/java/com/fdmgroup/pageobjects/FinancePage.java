package com.fdmgroup.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FinancePage {

	public static WebElement get2019Rev(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div[1]/div/table/tbody/tr[2]/td[3]"));
	}

	public static WebElement get2020Rev(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div[1]/div/table/tbody/tr[2]/td[2]"));
	}

	public static WebElement getCashFlowPerc(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div[1]/div/table/tbody/tr[8]/td[4]"));
	}

	public static WebElement getCashConvPerc(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div[1]/div/table/tbody/tr[9]/td[4]"));
	}

	public static WebElement getDivPerShr(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div[1]/div/table/tbody/tr[10]/td[4]"));
	}

	public static WebElement getCashPos(WebDriver driver) {
		return driver.findElement(By.xpath("//*[@id=\"section_3\"]/div/div[1]/div/table/tbody/tr[11]/td[4]"));
	}

}
