package com.omrbranch.stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC005_ChangeBookingStep {

	@Given("User quit native app")
	public void userQuitNativeApp() {
	}
	@Given("User is on the OMR Branch hotel web application")
	public void userIsOnTheOMRBranchHotelWebApplication() {
	}
	@When("User go to my account page")
	public void userGoToMyAccountPage() {
	}
	@When("User search the Order ID")
	public void userSearchTheOrderID() {
	}
	@Then("User should verify same booked Order ID is present or not")
	public void userShouldVerifySameBookedOrderIDIsPresentOrNot() {
	}
	@Then("User should verify same booked Hotel Name is present or not")
	public void userShouldVerifySameBookedHotelNameIsPresentOrNot() {
	}
	@Then("User should verify same booked Hotel Price is present or not")
	public void userShouldVerifySameBookedHotelPriceIsPresentOrNot() {
	}
	@When("User edit the Check-in Date {string}")
	public void userEditTheCheckInDate(String string) {
	}
	@Then("User should verify after modify check-in date success message {string}")
	public void userShouldVerifyAfterModifyCheckInDateSuccessMessage(String string) {
	}

}
