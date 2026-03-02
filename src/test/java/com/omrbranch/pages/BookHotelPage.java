package com.omrbranch.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.omrbranch.baseclass.BaseClass;

import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.ElementOption;
//4
public class BookHotelPage extends BaseClass {
	
	By textFirstHotel = By.xpath("//android.widget.TextView[@resource-id='book_hotel_text']");
	By rdoMyself=By.xpath("(//android.view.ViewGroup[@resource-id='book_hotel_booking_for'])[1]/android.widget.ImageView");
	By ddnSalutaion=By.xpath("//android.widget.TextView[@text='Select Salutation']");
	By ddnSalutionOption = By.xpath("//android.widget.TextView[@text='Ms.']");

	By txtFirstName=By.xpath("//android.widget.EditText[@resource-id='book_hotel_first_name']");
	By txtLastName=By.xpath("//android.widget.EditText[@resource-id='book_hotel_last_name']");
	By txtMobileNo=By.xpath("//android.widget.EditText[@resource-id='book_hotel_mobile_no']");
	By txtEmail=By.xpath("//android.widget.EditText[@resource-id='book_hotel_email']");
	By chckGst=By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_enter_gst']/android.widget.ImageView");
	By txtRegisterNo=By.xpath("//android.widget.EditText[@resource-id='book_hotel_registration']");
	By txtCompanyName=By.xpath("//android.widget.EditText[@resource-id='book_hotel_company_name']");
	By txtCompanyAddress=By.xpath("//android.widget.EditText[@resource-id='book_hotel_company_address']");
	By btnNext=By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_next_button']");
	By btnLateCheckIn=By.xpath("//android.widget.TextView[@resource-id='filter_option_late']");
	By txtOtherRequest=By.xpath("//android.widget.EditText[@content-desc='TextInput']");
	By btnNext2=By.xpath("//android.view.ViewGroup[@resource-id='book_hotel_next_button']");
	By btnCreditWeb=By.xpath("//h5[contains(text(),'Credit/Debit')]");
	
	By btnCredit=By.xpath("//android.widget.TextView[@text='Credit/Debit/ATM Card']");
	
	By ddnCardTypeWeb=By.xpath("//android.view.View[@resource-id='payment_type']");
	By ddnCardTypeOptionWeb=By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='Debit Card']");
	
	
	By ddnCardSelectMob=By.xpath("//android.view.View[@resource-id='card_type']");
	By ddnCardSelectOptionMob=By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='Visa']");

	By txtCardNumberMob=By.xpath("//android.widget.EditText[@resource-id='card_no']");
	By txtNameOnCardMob=By.xpath("//android.widget.EditText[@resource-id='card_name']");
	By ddnMonthMob=By.xpath("//android.view.View[@resource-id='card_month']");
	By ddnMonthSelectOptionMob=By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='July']");

	By ddnYearMob=By.xpath("//android.view.View[@resource-id='card_year']");
	By ddnYearSelectOptionMob=By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='2025']");

	By txtCvvMob=By.xpath("//android.widget.EditText[@resource-id='cvv']");

	By btnSubmitMob=By.xpath("//android.widget.Button[@resource-id='submitBtn']");


	
	
	
	By ddnCardType=By.id("payment_type");
	By ddnCardSelect=By.id("card_type");
	By txtCardNumber=By.id("card_no");
	By txtNameOnCard=By.id("card_name");
	By ddnMonth=By.id("card_month");
	By ddnYear=By.id("card_year");
	By txtCvv=By.id("cvv");
	By btnSubmit2=By.id("submitBtn");
	
	
	//By rdoVisa=By.xpath("//android.widget.CheckedTextView[@resource-id='android:id/text1' and @text='Visa']");
	



	public String getBookHotelTextMessageText() {
		elementGetText(findLocatorBy(textFirstHotel));
		return null;
		

	}

	public void addGuestDetails(String saluation,String firstName,String lastName,String mobileNum,String email) throws InterruptedException {
		Thread.sleep(4000);
		swipe();
		elementClick(findLocatorBy(rdoMyself));
		elementClick(findLocatorBy(ddnSalutaion));

		selectDropdownOption(findLocatorsBy(ddnSalutionOption),saluation);
		elementSendKeys(findLocatorBy(txtFirstName),firstName);
		elementSendKeys(findLocatorBy(txtLastName),lastName);
		swipe();
		elementSendKeys(findLocatorBy(txtMobileNo),mobileNum);
		elementSendKeys(findLocatorBy(txtEmail),email);
	
	}
	public void addGsTDetails(String regisNo,String companyName, String companyAddress) {
		

		elementClick(findLocatorBy(chckGst));
		elementSendKeys(findLocatorBy(txtRegisterNo),regisNo);
		swipe();
		elementSendKeys(findLocatorBy(txtCompanyName),companyName);
		elementSendKeys(findLocatorBy(txtCompanyAddress),companyAddress);
		elementClick(findLocatorBy(btnNext));
	}
	public void addSpecialRequest(String otherRequest) {
		elementClick(findLocatorBy(btnLateCheckIn));
		elementSendKeys(findLocatorBy(txtOtherRequest),otherRequest);
		elementClick(findLocatorBy(btnNext2));


	}

	public void addPayment(String debit,String visa,String cardNum, String cardName,String month,String year,String cvv) throws InterruptedException {
		Thread.sleep(9000);
//		try {
//		    elementClick(findLocatorBy(btnCredit));
//		} catch (Exception e) {
//		    System.out.println("Fallback to tap via TouchAction or JS-like click");
//		    WebElement el = findLocatorBy(btnCredit);
//		    TouchAction<?> touch = new TouchAction<>(androidDriver);
//		    touch.tap(ElementOption.element(el)).perform();
//		}
		
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * WebElement element =
		 * wait.until(ExpectedConditions.presenceOfElementLocated(btnCredit));
		 */
		
		elementClick(findLocatorBy(btnCredit));
		switchWindow();
		swipe();
		Thread.sleep(3000);
		elementClick(findLocatorBy(ddnCardTypeWeb));
		selectDropdownOption(findLocatorsBy(ddnCardTypeOptionWeb),debit);

		//selectOptionByText(findLocatorBy(ddnCardType),debit);

		elementClick(findLocatorBy(ddnCardSelectMob));
		selectDropdownOption(findLocatorsBy(ddnCardSelectOptionMob),visa);
		swipe();
		elementSendKeys(findLocatorBy(txtCardNumberMob),cardNum);
		elementSendKeys(findLocatorBy(txtNameOnCardMob),cardName);


	//	selectOptionByText(findLocatorBy(ddnCardSelect),visa);

 
		elementClick(findLocatorBy(ddnMonthMob));
		selectDropdownOption(findLocatorsBy(ddnMonthSelectOptionMob),month);

		elementClick(findLocatorBy(ddnYearMob));
		selectDropdownOption(findLocatorsBy(ddnYearSelectOptionMob),year);
		elementSendKeys(findLocatorBy(txtCvvMob),cvv);


//		elementSendKeys(findLocatorBy(txtCardNumber),cardNum);
//		elementSendKeys(findLocatorBy(txtNameOnCard),cardName);
//
//		selectOptionByText(findLocatorBy(ddnMonth),month);
//		
//		
//		selectOptionByText(findLocatorBy(ddnYear),year);
//		elementSendKeys(findLocatorBy(txtCvv),cvv);
		elementClick(findLocatorBy(btnSubmitMob));



		
	}
	/*
	 * public void printOrderId(String oderIdno) {
	 * Splitmethod(findLocatorBy(textorderId),oderIdno);
	 * elementGetText(findLocatorBy(textHotelName)); }
	 */
	
	
	
	
	
	
	
	
}


