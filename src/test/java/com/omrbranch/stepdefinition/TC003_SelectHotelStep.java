package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.objectmanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC003_SelectHotelStep {
	PageObjectManager pom=new PageObjectManager();

	@When("User scrolls down, save the first hotel name and hotel price")
	public void userScrollsDownSaveTheFirstHotelNameAndHotelPrice() {
		String firstHotelName = pom.getSelectHotelPage().firstHotelName();
		System.out.println(firstHotelName);
		String firstHotelPrice = pom.getSelectHotelPage().firstHotelPrice();
		System.out.println(firstHotelPrice);

		
	}
	@When("User select the first hotel and click ok to proceed to next page")
	public void userSelectTheFirstHotelAndClickOkToProceedToNextPage() {
		pom.getSelectHotelPage().clickOk();

	}
	@Then("User should verify after select success message {string}")
	public void userShouldVerifyAfterSelectSuccessMessage(String textBookHotel) {
//		String bookHotelTextMessageText = pom.getBookHotelPage().getBookHotelTextMessageText();
//		boolean b = bookHotelTextMessageText.contains(textBookHotel);
//		Assert.assertTrue("verify First Hotel name", b);
	}



}
