package com.fdmgroup.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverUtilities {
	private WebDriver driver;

	public WebDriver getDriver() {

		if (driver == null) {
			// create driver
			createDriver();
		}
		return this.driver;
	}

	public void createDriver() {
		String driverName = getDrivername();

		switch (driverName) {

		case "Google Chrome":
			System.setProperty("webdriver.com.driver", "chromedriver.exe");
			this.driver = new ChromeDriver();
			break;

		case "FireFrox":
			System.out.println("This is now using firefox driver");
			break;

		default:
			System.out.println("Browser is invalid");
		}
	}

	private String getDrivername() {
		String driverName = "";
		Properties config = new Properties();

		try {
			config.load(new FileInputStream("browser.properties"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		driverName = config.getProperty("browser");
		return driverName;
	}

}
