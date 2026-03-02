package com.omrbranch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;
//3
public class SelectHotelPage extends BaseClass{
	public  SelectHotelPage() {
		PageFactory.initElements(driver, this);
	}
	
	By textSelectHotel=By.xpath("//android.widget.TextView[@resource-id='select_hotel_text']");
	By textHotelName=By.xpath("//android.widget.TextView[@resource-id='hotel_name']");
	By textHotelPrice=By.xpath("//android.widget.TextView[@resource-id='hotel_price_with_tax']");
	By btnContinue=By.xpath("//android.view.ViewGroup[@resource-id='hotel_continue_button']");
	By btnOk=By.xpath("//android.widget.Button[@resource-id='android:id/button2']");
	public String getSelectHotelMessageText() {
		String textHotelName = elementGetText(findLocatorBy(textSelectHotel));
		System.out.println(textHotelName);
		return textHotelName;

	}
	public String firstHotelName() {
		
		swipe();
		String textHotelNamee = elementGetText(findLocatorBy(textHotelName));
		return textHotelNamee;
	

		
		
	}
	
	public String firstHotelPrice() {
		String firstPrice = elementGetText(findLocatorBy(textHotelPrice));
				return firstPrice;

	}
	
	public void clickOk() {
	elementClick(findLocatorBy(btnContinue));
	elementClick(findLocatorBy(btnOk));

	
	}


	
	
	
	
	
	
	
	
}
