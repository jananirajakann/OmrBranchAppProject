package com.omrbranch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;
//2
public class ExploreHotelPage extends BaseClass{
	public ExploreHotelPage() {
		PageFactory.initElements(driver, this);
	}
	
	By textUserMessage=By.xpath("//android.widget.TextView[@resource-id='header_welcome']");
	By ddnState=By.xpath("//android.widget.TextView[@text='Select State']");
	By ddnStateOptions=By.xpath("//android.widget.ScrollView[@content-desc='search_select_state flatlist']//android.widget.TextView");
	By ddnCity=By.xpath("//android.widget.TextView[@text='Select City']");
	By ddnCityOption=By.xpath("//android.widget.ScrollView[@content-desc='search_select_city flatlist']/android.view.ViewGroup//android.widget.TextView");
	By ddnRoom=By.xpath("//android.widget.TextView[@text='Select Room Type']");
	By ddnRoomOption=By.xpath("//android.widget.ScrollView[@content-desc='search_room_type flatlist']/android.view.ViewGroup//android.widget.TextView");
	By ddnCheckIn=By.xpath("//android.widget.EditText[@resource-id='search_select_checkin']");
	By btnCheckIn=By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
	By btnCheckOutText=By.xpath("//android.widget.EditText[@resource-id='search_select_checkout']");
	By ddnCheckOut=By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
	By ddnNoOfRoom=By.xpath("//android.widget.TextView[@text='No. Of Room']");
	By ddnRoomsOptions=By.xpath("//android.widget.ScrollView[@content-desc='search_select_no_of_rooms flatlist']/android.view.ViewGroup//android.widget.TextView");
	By ddnAdult=By.xpath("//android.widget.TextView[@text='No. Of Adults']");
	By ddnAdultOption=By.xpath("//android.widget.ScrollView[@content-desc='search_select_no_of_adults flatlist']/android.view.ViewGroup//android.widget.TextView");
	By txtChild=By.xpath("//android.widget.EditText[@resource-id='search_no_of_children']");
	By btnSearch=By.xpath("//android.widget.TextView[@text='Search']");
	By textErrorMessageState=By.xpath("//android.widget.TextView[@text='Please select state']");
	By textErrorMessagecity=By.xpath("//android.widget.TextView[@text='Please select city']");
	By textErrorMessageCheckOut=By.xpath("//android.widget.TextView[@text='Please select Check-out date']");
	By textErrorMessageCheckIn=By.xpath("//android.widget.TextView[@text='Please select Check-in date']");
	By textErrorMessageNoOfRooms=By.xpath("//android.widget.TextView[@text='Please select no. of rooms']");
	By textErrorMessageNoOfAdults=By.xpath("//android.widget.TextView[@text='Please select no. of adults']");


	
	
	public String getLoginSuccessMessageText() {
		String elementGetText = elementGetText(findLocatorBy(textUserMessage));
		return elementGetText;
		
	}
	
	
	public void searchHotels(String stateName,String cityName,String roomType,String checkInDate,String checkOutDate,String noOfRooms,String noOfAdults,String noOfChildren) {
		
		  elementClick(findLocatorBy(ddnState));
		  selectDropdownOption(findLocatorsBy(ddnStateOptions),stateName);
		
		  elementClick(findLocatorBy(ddnCity));
		  selectDropdownOption(findLocatorsBy(ddnCityOption),cityName);
		
		  elementClick(findLocatorBy(ddnRoom));
		  selectDropdownOption(findLocatorsBy(ddnRoomOption),roomType);
		
		  elementClick(findLocatorBy(ddnCheckIn));
		  elementClick(findLocatorBy(btnCheckIn));
		 
		  elementClick(findLocatorBy(btnCheckOutText));
		  elementClick(findLocatorBy(ddnCheckOut));
		
		  elementClick(findLocatorBy(ddnNoOfRoom));
		  selectDropdownOption(findLocatorsBy(ddnRoomsOptions),noOfRooms);
		
		  elementClick(findLocatorBy(ddnAdult));
		  selectDropdownOption(findLocatorsBy(ddnAdultOption),noOfAdults);
		  
		  elementSendKeys(findLocatorBy(txtChild),noOfChildren);
		  elementClick(findLocatorBy(btnSearch));
		
	}
	
	
	
	public void searchHotels(String stateName,String cityName,String checkInDate,String checkOutDate,String noOfRooms, String noOfAdults) {
	
			
			  elementClick(findLocatorBy(ddnState));
			  selectDropdownOption(findLocatorsBy(ddnStateOptions),stateName);
			
			  elementClick(findLocatorBy(ddnCity));
			  selectDropdownOption(findLocatorsBy(ddnCityOption),cityName);
			
			
			  elementClick(findLocatorBy(ddnCheckIn));
			  elementClick(findLocatorBy(btnCheckIn));
			
			  elementClick(findLocatorBy(btnCheckOutText));
			  elementClick(findLocatorBy(ddnCheckOut));
			
			  elementClick(findLocatorBy(ddnNoOfRoom));
			  selectDropdownOption(findLocatorsBy(ddnRoomsOptions),noOfRooms);
			
			  elementClick(findLocatorBy(ddnAdult));
			  selectDropdownOption(findLocatorsBy(ddnAdultOption),noOfAdults);
			  
			  
			  elementClick(findLocatorBy(btnSearch));
			
		}
	
	public void clickSearchButton() {
		elementClick(findLocatorBy(btnSearch));
		
	
	}
	
	public String getStateErrorMessageText() {
		String elementGetText = elementGetText(findLocatorBy(textErrorMessageState));
		//System.out.println(elementGetText);
		return elementGetText;
	}
	
	public String getCityeErrorMessageText() {
		String errorMessageCity = elementGetText(findLocatorBy(textErrorMessagecity));
		//System.out.println(errorMessageCity);
		return errorMessageCity;
	}
	
	public String getCheckInErrorMessageText() {
		String errorMessageCheckIn = elementGetText(findLocatorBy(textErrorMessageCheckIn));
		//System.out.println(errorMessageCheckIn);
		return errorMessageCheckIn;
	}
	
	public String getCheckOutErrorMessageText() {
		String errorMessageCheckOut  = elementGetText(findLocatorBy(textErrorMessageCheckOut));
		//System.out.println(errorMessageCheckOut);
		return errorMessageCheckOut;
	}
	
	public String getNoOfRoomErrorMessageText() {
		String errorMessageRoom = elementGetText(findLocatorBy(textErrorMessageNoOfRooms));
		//System.out.println(errorMessageRoom);
		return errorMessageRoom;
	}
	
	public String getNoOfAdultErrorMessageText() {
		String errorMessageAdult = elementGetText(findLocatorBy(textErrorMessageNoOfAdults));
		//System.out.println(errorMessageAdult);
		return errorMessageAdult;
		
		
	}
	
	
}
