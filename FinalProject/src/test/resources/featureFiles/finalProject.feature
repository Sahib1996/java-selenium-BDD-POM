@tag
Feature: Final Project Functionality

	  @tag1
	  Scenario: Entering all fields and click submit button
		Given driver and wait are set corrrectly
		And I am at FDM website Home Page
		When I click on Contact link
		Then I am navigated to contact page
		When I Select IT Department from the drop down 
		Then It should take screenshot 
		When I fill First name 
		Then First Name appear on the tab
		When I fill email in email tab
		Then Email  appear on the tab
		When I fill phone number in phonenumber tab
		Then phonenumber  appear on the tab
		When I enter Test in Message tab
		Then Test should appear on the tab
		When I click on Submit button
		Then It should remain on same page
		And should take screenshot of displayed error

  @tag2
  Scenario Outline: Clicking and navigating to all menus on home tab
    Given driver and wait are set corrrectly
		And I am at FDM website Home Page
    When I click on culture link and 
    Then I am navigated to culture page and check for social media buttons
    When I click on our work link
    Then I am navigated to Our Work page and check for social media buttons
    When I click on services link
    Then I am navigated to Services page and check for social media buttons
    When I click on investors link.
    Then I am navigated to Investors page and check for social media buttons
    When I click on contact link.
    Then I am navigated to contact page and check for social media buttons

	@tag3
  Scenario Outline: Clicking and navigating to all menus on home tab
    Given driver and wait are set corrrectly
		And I am at FDM website Home Page
		When I Hover cursor over Our Work Link
		And I click on the university button displayed
		Then Check the number of universities FDM recruit on university page
		When I click on the left arrow displayed on the bottom
		Then I check for number of high profile clients on the slides
		When I click on the view our brochure button
		Then I am navigated to Brochure Pdf
		When I click on back 
		Then I am navigated to University page 
		When I cick on GBR flag on the top right corner
		Then click on Deutsch location link

		
		@tag4
		Scenario Outline: Extracting data from Financial Highlights Page
    Given driver and wait are set corrrectly
		And I am at FDM Financial Highlights Page
		When I compare revenue of 2019 and 2020
		Then I extracted the results that have positive change
	  Then I extracted the item that has the biggest minus change
	
		

   