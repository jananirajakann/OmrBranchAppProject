package com.omrbranch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;
//5
public class BookingConfirmPage extends BaseClass {
	
	public BookingConfirmPage() {
		PageFactory.initElements(driver, this);
	}
	By txtuserName =By.xpath("//input[@id='email']");
	By txtPassword=By.xpath("//input[@id='pass']");
	By btnLogin=By.xpath("//button[@value='login']");


	By lnkWelcomeText=By.xpath("//a[@data-testid='username']");
	By lnkMyBooking=By.xpath("//button[contains(text(),'Booking')]");
	By txtBooking=By.xpath("//input[@name='search']");
	
	
	
	By lnkMyAccount=By.xpath("//a[@class='dropdown-item padding_manage acc_anchor border-bottom pro_rel']");
	By txtSearchId=By.xpath("//input[@name='search']");
	By textorderId=By.name("booking-code");
	By textHotelName=By.name("//h2[@name='booking-code']//following::strong");
	
//	By lnkWelcomeText=By.xpath("//a[@data-testid='username']");
//	By lnkMyAccount=By.xpath("//a[@class='dropdown-item padding_manage acc_anchor border-bottom pro_rel']");
//	//By btnMyBooking=By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_my_booking']");
//	By txtSearchOrderId=By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_my_booking']");
//	By hotelOrderId=By.xpath("//android.widget.TextView[@resource-id='hotel_booking_id' and @text='#AFRZL57100']");
//	By textHotelPrice=By.xpath("//android.widget.TextView[@resource-id='hotel_price_with_tax']");
//	
	
	public void btnMyBooking(String orderidSearch,String username,String password) {
		enterApplnUrl("https://www.omrbranch.com/");
		maximizeWindow();
		elementSendKeys(findLocatorBy(txtuserName),username);
		elementSendKeys(findLocatorBy(txtPassword),password);
		elementClick(findLocatorBy(btnLogin));


		elementClick(findLocatorBy(lnkWelcomeText));
		elementClick(findLocatorBy(lnkMyBooking));
		elementSendKeys(findLocatorBy(txtBooking),orderidSearch);

	}
	
	public String getOrderId(String orderId) {
		 String getOrderId = Splitmethod(findLocatorBy(textorderId),orderId);
		return getOrderId;
	}

	public String getBookMsgText() {
		 String getHotelBooked = elementGetText(findLocatorBy(textHotelName));
		return getHotelBooked;
	}


}


