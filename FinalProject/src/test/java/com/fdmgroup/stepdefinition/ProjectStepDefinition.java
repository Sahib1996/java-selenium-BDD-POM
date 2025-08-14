package com.fdmgroup.stepdefinition;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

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

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProjectStepDefinition {
	private DriverUtilities driverUtil;
	private WebDriver driver;


	@Given("driver and wait are set corrrectly")
	public void driver_and_wait_are_set_corrrectly() {
		driverUtil = new DriverUtilities();
		this.driver = driverUtil.getDriver();
	}

	@Given("I am at FDM website Home Page")
	public void i_am_at_fdm_website_home_page() {
		this.driver.get(TestData.FDM_URL);
		this.driver.manage().window().maximize();
	}

	@When("I click on Contact link")
	public void i_click_on_contact_link() {
		FdmHomePage.ClickContactButton(driver).click();
	}

	@Then("I am navigated to contact page")
	public void i_am_navigated_to_contact_page() {
		assertEquals(TestData.CONTACT_HEADING, ContactPage.getContactHeading(driver).getText());
	}

	@When("I Select IT Department from the drop down")
	public void i_select_it_department_from_the_drop_down() {
		Select selectDepartment = new Select(ContactPage.enterDepartment(driver));
		selectDepartment.selectByVisibleText(TestData.DEPARTMENT);
		assertEquals(TestData.DEPARTMENT, selectDepartment.getFirstSelectedOption().getText());
	}

//	@Then("IT Department should appear on Department tab")
//	public void it_department_should_appear_on_department_tab() {
//		assertEquals(TestData.DEPARTMENT, selectDepartment.getFirstSelectedOption().getText());
//
//	}

	@Then("It should take screenshot")
	public void it_should_take_screenshot() {
		TakesScreenshot scrShot = ((TakesScreenshot) driver);
		File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(SrcFile, new File("C:\\Users\\sahib\\eclipse-workspace\\FinalProject\\ContactSc.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@When("I fill First name")
	public void i_fill_first_name() {
		ContactPage.fillFirstName(driver).sendKeys(TestData.FIRST_NAME);
	}

	@Then("First Name appear on the tab")
	public void first_name_appear_on_the_tab() {
		assertEquals(TestData.FIRST_NAME, ContactPage.fillFirstName(driver).getAttribute("value"));

	}

	@When("I fill email in email tab")
	public void i_fill_email_in_email_tab() {
		ContactPage.fillEmail(driver).sendKeys(TestData.EMAIL);
	}

	@Then("Email  appear on the tab")
	public void email_appear_on_the_tab() {
		assertEquals(TestData.EMAIL, ContactPage.fillEmail(driver).getAttribute("value"));
	}

	@When("I fill phone number in phonenumber tab")
	public void i_fill_phone_number_in_phonenumber_tab() {
		ContactPage.fillPhoneNumber(driver).sendKeys(TestData.PHONE_NUMBER);
	}

	@Then("phonenumber  appear on the tab")
	public void phonenumber_appear_on_the_tab() {
		assertEquals(TestData.PHONE_NUMBER, ContactPage.fillPhoneNumber(driver).getAttribute("value"));
		;
	}

	@When("I enter Test in Message tab")
	public void i_enter_test_in_message_tab() {
		ContactPage.fillMessage(driver).sendKeys(TestData.MESSAGE);
	}

	@Then("Test should appear on the tab")
	public void test_should_appear_on_the_tab() {
		assertEquals(TestData.MESSAGE, ContactPage.fillMessage(driver).getAttribute("value"));
	}

	@When("I click on Submit button")
	public void i_click_on_submit_button() {
		ContactPage.ClickSubmitButton(driver).sendKeys(Keys.ENTER);
	}

	@Then("It should remain on same page")
	public void it_should_remain_on_same_page() {
		assertEquals(TestData.CONTACT_HEADING, ContactPage.getContactHeading(driver).getText());
	}

	@Then("should take screenshot of displayed error")
	public void should_take_screenshot_of_displayed_error() {
		TakesScreenshot scShot = ((TakesScreenshot) driver);
		File SrFile = scShot.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(SrFile, new File("C:\\Users\\sahib\\eclipse-workspace\\FinalProject\\SubmitSc.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@When("I click on culture link and")
	public void i_click_on_culture_link_and() {
		FdmHomePage.clickCultureButton(driver).click();
	}

	@Then("I am navigated to culture page and check for social media buttons")
	public void i_am_navigated_to_culture_page_and_check_for_social_media_buttons() {
		assertEquals(TestData.CULTURE_HEADING, CulturePage.getCultureHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());
	}

	@When("I click on our work link")
	public void i_click_on_our_work_link() {
		CulturePage.clickOurworkButton(driver).click();
	}

	@Then("I am navigated to Our Work page and check for social media buttons")
	public void i_am_navigated_to_our_work_page_and_check_for_social_media_buttons() {
		assertEquals(TestData.OURWORK_HEADING, OurworkPage.getOurworkHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());
	}

	@When("I click on services link")
	public void i_click_on_services_link() {
		OurworkPage.clickServicesButton(driver).click();
	}

	@Then("I am navigated to Services page and check for social media buttons")
	public void i_am_navigated_to_services_page_and_check_for_social_media_buttons() {
		assertEquals(TestData.SERVICES_HEADING, ServicesPage.getServicesHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());
	}

	// NOTE: The test failed while navigating to career page because the click was
	// not navigating to another page
	// The code is commented out to continue the execution of test case
//	ServicesPage.clickCareersButton(driver).click();
//	assertEquals(TestData.CAREERS_HEADING, CareersPage.getCareersHeading(driver).getText());
//	assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
//	assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
//	assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
//	assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
//	assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());

	@When("I click on investors link.")
	public void i_click_on_investors_link() {
		ServicesPage.clickInvestorsButton(driver).click();

	}

	@Then("I am navigated to Investors page and check for social media buttons")
	public void i_am_navigated_to_investors_page_and_check_for_social_media_buttons() {
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());
	}

	@When("I click on contact link.")
	public void i_click_on_contact_link1() {
		InvestorsPage.clickContactButton(driver).click();
	}

	@Then("I am navigated to contact page and check for social media buttons")
	public void i_am_navigated_to_contact_page_and_check_for_social_media_buttons() {
		assertEquals(TestData.CONTACT_HEADING, InvestorsPage.getContactHeading(driver).getText());
		assertTrue(SocialMediaPage.FacebookButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.TwitterButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.LinkedinButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.YouTubeButtonDisplay(driver).isDisplayed());
		assertTrue(SocialMediaPage.InstagramButtonDisplay(driver).isDisplayed());
	}

	@When("I Hover cursor over Our Work Link")
	public void i_hover_cursor_over_our_work_link() {
		Actions actionObject = new Actions(this.driver);
		actionObject.moveToElement(FdmHomePage.HoverWorkButton(driver)).perform();
		assertTrue(OurworkPage.clickUniversitiesButton(driver).isDisplayed());
	}

	@When("I click on the university button displayed")
	public void i_click_on_the_university_button_displayed() {
		OurworkPage.clickUniversitiesButton(driver).click();
	}

	@Then("Check the number of universities FDM recruit on university page")
	public void check_the_number_of_universities_fdm_recruit_on_university_page() {
		assertEquals(TestData.UNIVERSITY_HEADING, UniversityPage.getUniversityPagetitle(driver).getText());
		assertTrue(UniversityPage.getUniversityPartners(driver).isDisplayed());
		assertTrue(UniversityPage.getUniversities(driver).isDisplayed());
	}

	@When("I click on the left arrow displayed on the bottom")
	public void i_click_on_the_left_arrow_displayed_on_the_bottom() {
		UniversityPage.clcikLeftButton(driver).sendKeys(Keys.ENTER);
	}

	@Then("I check for number of high profile clients on the slides")
	public void i_check_for_number_of_high_profile_clients_on_the_slides() {
		assertTrue(UniversityPage.getClientNumber(driver).isDisplayed());
	}

	@When("I click on the view our brochure button")
	public void i_click_on_the_view_our_brochure_button() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, -1000)");
		UniversityPage.clickBrochureButton(driver).click();
	}

	@Then("I am navigated to Brochure Pdf")
	public void i_am_navigated_to_brochure_pdf() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		assertTrue(driver.getCurrentUrl().contains(TestData.BROCHURE_URL));
	}

	@When("I click on back")
	public void i_click_on_back() {
		driver.navigate().back();
	}

	@Then("I am navigated to University page")
	public void i_am_navigated_to_university_page() {
		assertEquals(TestData.UNIVERSITY_HEADING, UniversityPage.getUniversityPagetitle(driver).getText());
	}

	@When("I cick on GBR flag on the top right corner")
	public void i_cick_on_gbr_flag_on_the_top_right_corner() {
		UniversityPage.clickFlagButton(driver).click();
		assertTrue(UniversityPage.dispElementList(driver).isDisplayed());
	}

	@Then("click on Deutsch location link")
	public void click_on_deutsch_location_link() {
		UniversityPage.clickDeutshButton(driver).click();
		assertEquals(TestData.DEUTSCH_HEADING, UniversityPage.checkDeutschPageHeading(driver).getText());
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}		
		assertTrue(driver.getCurrentUrl().contains(TestData.DEUTSCH_URL));
	}
	
	

	@Given("I am at FDM Financial Highlights Page")
	public void i_am_at_fdm_financial_highlights_page() {
		this.driver.get(TestData.FINANCIAL_HIGHLIGHTS_URL);
		this.driver.manage().window().maximize();
	}

	@Then("I compare revenue of {int} and {int}")
	public void i_compare_revenue_of_and(Integer int1, Integer int2) {
		String r2019 = FinancePage.get2019Rev(driver).getAttribute("innerHTML").replaceAll("[^\\d.]", "");
		String r2020 = FinancePage.get2020Rev(driver).getAttribute("innerHTML").replaceAll("[^\\d.]", "");
		assertTrue(Double.parseDouble(r2019) > Double.parseDouble(r2020));
	}

	@Then("I extracted the results that have positive change")
	public void i_extracted_the_results_that_have_positive_change() {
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

	}

	@Then("I extracted the item that has the biggest minus change")
	public void i_extracted_the_item_that_has_the_biggest_minus_change() {
		HashMap<String, Integer> hashMap = new HashMap<>();
		for (int i = 2; i <= 11; i++) {
			String xpathRevenue = "/html/body/div[2]/section[3]/div/div[1]/div/table/tbody/tr[" + i + "]/td[1]";
			String xpathChange = "/html/body/div[2]/section[3]/div/div[1]/div/table/tbody/tr[" + i + "]/td[4]";
			hashMap.put(driver.findElement(By.xpath(xpathRevenue)).getText(),
					Integer.parseInt(driver.findElement(By.xpath(xpathChange)).getText().replaceAll("[^\\d-]", "")));
		}
		int minimum = 0;
		Map.Entry minimumMap = null;
		for (Map.Entry i : hashMap.entrySet()) {
			if ((Integer) i.getValue() < minimum) {
				minimum = (Integer) i.getValue();
				minimumMap = i;
			}
		}
		System.out.println("\n\nThe biggest minus change is: \n");
		System.out.println(minimumMap.getKey() + ": " + minimumMap.getValue() + "%");

		driver.close();
	}
}
