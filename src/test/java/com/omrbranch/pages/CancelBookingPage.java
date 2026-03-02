package com.omrbranch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;
//8
public class CancelBookingPage extends BaseClass {
	
	public CancelBookingPage() {
		PageFactory.initElements(driver, this);
	}
	By lnkWelcomeText=By.xpath("//a[@data-testid='username']");
	By lnkMyAccount=By.xpath("//a[@class='dropdown-item padding_manage acc_anchor border-bottom pro_rel']");
	By txtSearchId=By.xpath("//input[@name='search']");
	By textSearchOrderId=By.xpath("//div[@class='room-code']");
	By texthotelBookingTitle=By.xpath("//div[@class='col-md-7 mobile-space-none']//child::h5");
	By btnCancel=By.xpath("//a[@class='cancle btn filter_btn']");
	By textCancelMessage=By.xpath("//li[@class='alertMsg']");
	
	
	
	public void cancelOptions(String cancelOrderId) {
		elementClick(findLocatorBy(lnkWelcomeText));
		elementClick(findLocatorBy(lnkMyAccount));
		elementSendKeys(findLocatorBy(txtSearchId),cancelOrderId);	

	}
 
	public String printCancelOrderId(String cancelOrderId) {
	 String getOrderId = SplitmethodForFrstIndex(findLocatorBy(textSearchOrderId),cancelOrderId);
	return getOrderId;
	}
	
	public String printCancelOrderHotelName() {
		String cancelOrderName = elementGetText(findLocatorBy(texthotelBookingTitle));
		return cancelOrderName;
	}
	
	public void clickCancelButton() {
		elementClick(findLocatorBy(btnCancel));
		ClickOk();
	}
	
	public String cancelMessage() {
		String cancel = elementGetText(findLocatorBy(textCancelMessage));
		return cancel;
			
	}
	
	
	
}
