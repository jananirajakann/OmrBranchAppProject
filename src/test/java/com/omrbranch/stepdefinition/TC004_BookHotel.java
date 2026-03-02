package com.omrbranch.stepdefinition;

import java.util.List;
import java.util.Map;

import com.omrbranch.objectmanager.PageObjectManager;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC004_BookHotel {
	PageObjectManager pom=new PageObjectManager();

	@When("User scroll down and  add Guest Details {string},{string},{string},{string} and {string}")
	public void userScrollDownAndAddGuestDetailsAnd(String stateName, String cityName, String noOfRoom, String noOfAdults, String noOfChilds) throws InterruptedException {
	
	pom.getBookHotelPage().addGuestDetails(stateName, cityName, noOfRoom, noOfAdults, noOfChilds);
	
	}
	@When("User add GST Details {string},{string} and {string}")
	public void userAddGSTDetailsAnd(String txtRegisterNumber, String txtCompanyName, String txtCompanyAddress) throws InterruptedException {
		pom.getBookHotelPage().addGsTDetails(txtRegisterNumber, txtCompanyName, txtCompanyAddress);
	}
	@When("User add Special Request {string}")
	public void userAddSpecialRequest(String string) {
		pom.getBookHotelPage().addSpecialRequest(string);
	}
	@When("User click credit\\/Debit\\/ATM Card and click card type as debit card and enter the payment details")
	public void userClickCreditDebitATMCardAndClickCardTypeAsDebitCardAndEnterThePaymentDetails(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
	
		List<Map<String, String>> cardDetailsList = dataTable.asMaps(String.class, String.class);

	    for (Map<String, String> cardDetails : cardDetailsList) {
	        String cardType = "Debit Card";  
	        String selectCard = cardDetails.get("Select Card");
	        String cardNo = cardDetails.get("Card No");
	        String cardName = cardDetails.get("Card Name");
	        String month = cardDetails.get("Month");
	        String year = cardDetails.get("Year"); 
	        String cvv = cardDetails.get("CVV");

	        pom.getBookHotelPage().addPayment(cardType, selectCard, cardNo, cardName, month, year, cvv);
	}
	
	}
	
	@When("User should verify after hotel booking success message {string} and save the order ID")
	public void userShouldVerifyAfterHotelBookingSuccessMessageAndSaveTheOrderID(String textOrderId) {
		pom.getBookingConfirmPage().getOrderId(textOrderId);

	}
	
	@When("User click credit\\/Debit\\/ATM Card and click card type as credit card and enter the payment details")
	public void userClickCreditDebitATMCardAndClickCardTypeAsCreditCardAndEnterThePaymentDetails(io.cucumber.datatable.DataTable dataTable) {
	   
	}



	@Then("User should verify same selected Hotel is booked or not")
	public void userShouldVerifySameSelectedHotelIsBookedOrNot() {
	}
	
	










}
