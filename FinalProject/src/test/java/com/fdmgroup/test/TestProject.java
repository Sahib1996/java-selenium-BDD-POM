package com.fdmgroup.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.commons.io.FileUtils;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.fdmgroup.pageobjects.CareersPage;
import com.fdmgroup.pageobjects.ContactPage;
import com.fdmgroup.pageobjects.CulturePage;
import com.fdmgroup.pageobjects.FdmHomePage;
import com.fdmgroup.pageobjects.FinancePage;
import com.fdmgroup.pageobjects.InvestorsPage;
import com.fdmgroup.pageobjects.OurworkPage;
import com.fdmgroup.pageobjects.ServicesPage;
import com.fdmgroup.pageobjects.SocialMediaPage;
import com.fdmgroup.pageobjects.UniversityPage;
import com.fdmgroup.testdata.TestData;
import com.fdmgroup.utilities.DriverUtilities;

public class TestProject {
	private DriverUtilities driverUtil;
	private WebDriver driver;

	@Before
	public void setUp() {
		driverUtil = new DriverUtilities();
		this.driver = driverUtil.getDriver();
	}
	
	//TEST CASE 1//
	@Test
	public void projectTest() throws InterruptedException, IOException {
//		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		WebDriverWait wait = new WebDriverWait(driver, 120);
		this.driver.get(TestData.FDM_URL);
		this.driver.manage().window().maximize();
		
		//STEP 1
		FdmHomePage.ClickContactButton(driver).click();
		wait.until(ExpectedConditions.visibilityOf(ContactPage.getContactHeading(driver)));
		assertEquals(TestData.CONTACT_HEADING, ContactPage.getContactHeading(driver).getText());
		
		//STEP 2
		Select selectDepartment = new Select(ContactPage.enterDepartment(driver));
		selectDepartment.selectByVisibleText(TestData.DEPARTMENT);
		TakesScreenshot scrShot = ((TakesScreenshot) driver);
		File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(SrcFile, new File("C:\\Users\\sahib\\eclipse-workspace\\FinalProject\\ContactSc.png"));
		assertEquals(TestData.DEPARTMENT, selectDepartment.getFirstSelectedOption().getText());

		//STEP 3
		ContactPage.fillFirstName(driver).sendKeys(TestData.FIRST_NAME);
		wait.until(ExpectedConditions.visibilityOf(ContactPage.fillFirstName(driver)));
		assertEquals(TestData.FIRST_NAME, ContactPage.fillFirstName(driver).getAttribute("value"));


		//STEP 4
		ContactPage.fillEmail(driver).sendKeys(TestData.EMAIL);
		wait.until(ExpectedConditions.visibilityOf(ContactPage.fillEmail(driver)));
		assertEquals(TestData.EMAIL, ContactPage.fillEmail(driver).getAttribute("value"));

		//STEP 5
		ContactPage.fillPhoneNumber(driver).sendKeys(TestData.PHONE_NUMBER);
		wait.until(ExpectedConditions.visibilityOf(ContactPage.fillPhoneNumber(driver)));
		assertEquals(TestData.PHONE_NUMBER, ContactPage.fillPhoneNumber(driver).getAttribute("value"));

		//STEP 6
		ContactPage.fillMessage(driver).sendKeys(TestData.MESSAGE);
		wait.until(ExpectedConditions.visibilityOf(ContactPage.fillMessage(driver)));
		assertEquals(TestData.MESSAGE, ContactPage.fillMessage(driver).getAttribute("value"));

		//STEP 7
		ContactPage.ClickSubmitButton(driver).sendKeys(Keys.ENTER);
		TakesScreenshot scShot = ((TakesScreenshot) driver);
		File SrFile = scShot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(SrFile, new File("C:\\Users\\sahib\\eclipse-workspace\\FinalProject\\SubmitSc.png"));
		assertEquals(TestData.CONTACT_HEADING, ContactPage.getContactHeading(driver).getText());
	}
	
	
	//TEST CASE 2 
	
	@Test
	public void projectTest2() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, 120);
		this.driver.get(TestData.FDM_URL);
		this.driver.manage().window().maximize();

		//STEP 1
		wait.until(ExpectedConditions.visibilityOf(FdmHomePage.ClickContactButton(driver)));
		FdmHomePage.clickCultureButton(driver).click();
		wait.until(ExpectedConditions.visibilityOf(CulturePage.getCultureHeading(driver)));
		assertEquals(TestData.CULTURE_HEADING, CulturePage.getCultureHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());

		//STEP 2
		wait.until(ExpectedConditions.visibilityOf(CulturePage.clickOurworkButton(driver)));
		CulturePage.clickOurworkButton(driver).click();
		wait.until(ExpectedConditions.visibilityOf(OurworkPage.getOurworkHeading(driver)));
		assertEquals(TestData.OURWORK_HEADING, OurworkPage.getOurworkHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());

		//STEP 3
		wait.until(ExpectedConditions.visibilityOf(OurworkPage.clickServicesButton(driver)));
		OurworkPage.clickServicesButton(driver).click();
		wait.until(ExpectedConditions.visibilityOf(ServicesPage.getServicesHeading(driver)));
		assertEquals(TestData.SERVICES_HEADING, ServicesPage.getServicesHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());

//		ServicesPage.clickCareersButton(driver).click();
//		assertEquals(TestData.CAREERS_HEADING, CareersPage.getCareersHeading(driver).getText());
//		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
//		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
//		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
//		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
//		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());

		//STEP 4
		wait.until(ExpectedConditions.visibilityOf(ServicesPage.clickInvestorsButton(driver)));
		ServicesPage.clickInvestorsButton(driver).click();
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());

		//STEP 5
		wait.until(ExpectedConditions.visibilityOf(InvestorsPage.clickContactButton(driver)));
		InvestorsPage.clickContactButton(driver).click();
		wait.until(ExpectedConditions.visibilityOf(InvestorsPage.getContactHeading(driver)));
		assertEquals(TestData.CONTACT_HEADING, InvestorsPage.getContactHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());
	}

	//TEST CASE 3
	@Test
	public void projectTest3() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, 120);
		this.driver.get(TestData.FDM_URL);
		this.driver.manage().window().maximize();

		//STEP 1
		Actions actionObject = new Actions(this.driver);
		actionObject.moveToElement(FdmHomePage.HoverWorkButton(driver)).perform();
		assertTrue(OurworkPage.clickUniversitiesButton(driver).isDisplayed());

		//STEP 2
		OurworkPage.clickUniversitiesButton(driver).click();
		assertEquals(TestData.UNIVERSITY_HEADING, UniversityPage.getUniversityPagetitle(driver).getText());
		assertTrue(UniversityPage.getUniversityPartners(driver).isDisplayed());
		assertTrue(UniversityPage.getUniversities(driver).isDisplayed());

		//STEP 3
		UniversityPage.clcikLeftButton(driver).sendKeys(Keys.ENTER);
		assertTrue(UniversityPage.getClientNumber(driver).isDisplayed());

		
		//STEP 4
		wait.until(ExpectedConditions.visibilityOf(UniversityPage.clickBrochureButton(driver)));
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, -1000)");
		UniversityPage.clickBrochureButton(driver).click();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		assertTrue(driver.getCurrentUrl().contains(TestData.BROCHURE_URL));

		
		//STEP 5
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.navigate().back();
		assertEquals(TestData.UNIVERSITY_HEADING, UniversityPage.getUniversityPagetitle(driver).getText());

		//STEP 6
		UniversityPage.clickFlagButton(driver).click();
		assertTrue(UniversityPage.dispElementList(driver).isDisplayed());

		//STEP 7
		wait.until(ExpectedConditions.visibilityOf(UniversityPage.clickDeutshButton(driver)));
		UniversityPage.clickDeutshButton(driver).click();
		assertEquals(TestData.DEUTSCH_HEADING, UniversityPage.checkDeutschPageHeading(driver).getText());
		assertTrue(driver.getCurrentUrl().contains(TestData.DEUTSCH_URL));

		//STEP 8
		driver.navigate().back();
		assertEquals(TestData.UNIVERSITY_HEADING, UniversityPage.getUniversityPagetitle(driver).getText());

	}

	
	//TEST CASE 4
	@Test
	public void projectTest4() throws InterruptedException, IOException {
		WebDriverWait wait = new WebDriverWait(driver, 120);
		this.driver.get(TestData.FINANCIAL_HIGHLIGHTS_URL);
		this.driver.manage().window().maximize();

		
		//STEP 1
		String r2019 = FinancePage.get2019Rev(driver).getAttribute("innerHTML").replaceAll("[^\\d.]", "");
		String r2020 = FinancePage.get2020Rev(driver).getAttribute("innerHTML").replaceAll("[^\\d.]", "");
		assertTrue(Double.parseDouble(r2019) > Double.parseDouble(r2020));
		
		
		//STEP 2
		HashMap<String, Integer> hashMap = new HashMap<>();
		for (int i = 2; i <= 11; i++) {
			String RevenueXpath = "/html/body/div[2]/section[3]/div/div[1]/div/table/tbody/tr[" + i + "]/td[1]";
			String ChangeXpath = "/html/body/div[2]/section[3]/div/div[1]/div/table/tbody/tr[" + i + "]/td[4]";
			hashMap.put(driver.findElement(By.xpath(RevenueXpath)).getText(),
					Integer.parseInt(driver.findElement(By.xpath(ChangeXpath)).getText().replaceAll("[^\\d-]", "")));
		}

		System.out.println("The positive percentage changes are : \n");
		for (Map.Entry i : hashMap.entrySet()) {
			if ((Integer) i.getValue() > 0)
				System.out.println(i.getKey() + ": " + i.getValue() + "%");
		}

		
		// Step 3
		int minimum = 0;
		Map.Entry minimumMap = null;
		for (Map.Entry i : hashMap.entrySet()) {
			if ((Integer) i.getValue() < minimum) {
				minimum = (Integer) i.getValue();
				minimumMap = i;
			}
		}
		System.out.println("\n\nMost negative change is: \n");
		System.out.println(minimumMap.getKey() + ": " + minimumMap.getValue() + "%");

		driver.close();
	}

}
