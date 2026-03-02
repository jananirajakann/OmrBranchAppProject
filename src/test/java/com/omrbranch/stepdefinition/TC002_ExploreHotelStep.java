package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.objectmanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC002_ExploreHotelStep {
	PageObjectManager pom=new PageObjectManager();



	@When("User search hotel {string},{string},{string},{string},{string},{string},{string} and {string}")
	public void userSearchHotelAnd(String stateName, String cityName, String roomType, String checkIn, String checkOut, String noOfRoom, String noOfAdults, String noOfChilds) {
		pom.getExploreHotelPage().searchHotels(stateName, cityName, roomType, checkIn, checkOut, noOfRoom, noOfAdults, noOfChilds);

	}
	@Then("User should verify after search hotel success message {string}")
	public void userShouldVerifyAfterSearchHotelSuccessMessage(String textHotelSuccessMessage) {
		String selectHotelMessageText = pom.getSelectHotelPage().getSelectHotelMessageText();
		boolean b = selectHotelMessageText.contains(textHotelSuccessMessage);
		Assert.assertTrue("verify Hotel Name displayed", b);

	}


	@When("User search hotel {string},{string},{string},{string},{string} and {string}")
	public void userSearchHotelAnd(String stateName, String cityName, String checkIn, String checkOut, String noOfRoom, String noOfAdults) {
		pom.getExploreHotelPage().searchHotels(stateName, cityName, checkIn, checkOut, noOfRoom, noOfAdults);

	}



	@Then("User click Search button")
	public void userClickSearchButton() {
		pom.getExploreHotelPage().clickSearchButton();
	}
	@Then("User should verify after search hotel error message {string}, {string}, {string}, {string}, {string} and {string}")
	public void userShouldVerifyAfterSearchHotelErrorMessageAnd(String textSelectStateErrorMessage, String textSelectCityErrorMessage, String textSelectCheckInErrorMessage, String textSelectCheckOutErrorMessage, String textSelectNoOfRoomsErrorMessage, String textSelectNoOfAdultsErrorMessage) {
		String stateErrorMessageText = pom.getExploreHotelPage().getStateErrorMessageText();
		Assert.assertEquals("verify State  Message", textSelectStateErrorMessage,stateErrorMessageText);
		
		String cityeErrorMessageText = pom.getExploreHotelPage().getCityeErrorMessageText();
		Assert.assertEquals("verify City Message", textSelectCityErrorMessage,cityeErrorMessageText);
		
		String checkInErrorMessageText = pom.getExploreHotelPage().getCheckInErrorMessageText();
		Assert.assertEquals("verify CheckIn  Message",textSelectCheckInErrorMessage ,checkInErrorMessageText);

		String checkOutErrorMessageText = pom.getExploreHotelPage().getCheckOutErrorMessageText();
		Assert.assertEquals("verify CheckOut  Message", textSelectCheckOutErrorMessage,checkOutErrorMessageText);
		
		String noOfRoomErrorMessageText = pom.getExploreHotelPage().getNoOfRoomErrorMessageText();
		Assert.assertEquals("verify No of Room Message", textSelectNoOfRoomsErrorMessage,noOfRoomErrorMessageText);
		
		String noOfAdultErrorMessageText = pom.getExploreHotelPage().getNoOfAdultErrorMessageText();
		Assert.assertEquals("verify No of Adult Message", textSelectNoOfAdultsErrorMessage,noOfAdultErrorMessageText);
	}




}
