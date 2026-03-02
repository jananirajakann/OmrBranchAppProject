package com.omrbranch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;

public class ChangeBookingPage extends BaseClass {
//6	
	public  ChangeBookingPage() {
		PageFactory.initElements(driver, this);
	}
	
	By textsrcOrderId=By.xpath("//div[@class='room-code']");
	By textHotelName1=By.xpath("//div[@class='col-md-7 mobile-space-none']//child::h5");
	By textHotelCost1=By.xpath("//strong[@class='total-prize']");
	By btnEdit=By.xpath("//button[@class='edit btn filter_btn']");
	By ddnChkInDate=By.name("check_in");
	By ddnChkInDateText=By.xpath("//a[text()='31']");
	By ddnChkOutDate=By.name("check_out");
	By ddnChkOutDateTxt=By.xpath("//a[text()='2']");
	By btnConfirm=By.xpath("//button[contains(text(),'Confirm')]\\\"");
	By textSuccessfullMessage=By.xpath("//li[@class='alertMsg']");
	

	

	
	
	public String printUpdateHotelId(String orderId) {
		String hotelId = SplitmethodForFrstIndex(findLocatorBy(textHotelName1),orderId);
		return hotelId;

	}
	
	public String printUpdateHotelPrice() {
		String hotelId = elementGetText(findLocatorBy(textHotelName1));
		return hotelId;
	}
	public void updateDate() {
		elementClick(findLocatorBy(ddnChkInDate));
		elementClick(findLocatorBy(ddnChkInDateText));

		elementClick(findLocatorBy(ddnChkOutDate));
		elementClick(findLocatorBy(ddnChkOutDateTxt));
		
		elementClick(findLocatorBy(btnConfirm));


	}
	
	public String successMessage() {
			String succMess = elementGetText(findLocatorBy(textSuccessfullMessage));
			return succMess;
	}
	

}
