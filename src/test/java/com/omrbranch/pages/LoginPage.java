package com.omrbranch.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.baseclass.BaseClass;
//1
public class LoginPage extends BaseClass {
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	By txtUsername=By.xpath("//android.widget.EditText[@content-desc='Email Address']");
	By txtPassword =By.xpath("//android.widget.EditText[@content-desc='Password']");
	By btnLogin=By.xpath("//android.widget.TextView[@text='Login']");
	By textErrorInvaidUsername=By.xpath("//android.widget.TextView[@resource-id='login_error_message']");
	By textErrorInvalidPasword=By.xpath("//android.widget.TextView[@resource-id='login_error_message']");
	By texErrorUserdonotexist=By.xpath("//android.widget.TextView[@resource-id='login_error_message']");
	
	  public void Login(String userName, String password) {
		  
	  elementSendKeys(findLocatorBy(txtUsername),userName);
	  elementSendKeys(findLocatorBy(txtPassword),password);
	  elementClick(findLocatorBy(btnLogin));
	
}
	  
	  public String getLoginErrorMessageText() {
			String elementGetText = elementGetText(findLocatorBy(textErrorInvaidUsername));
			return elementGetText;
			
		}
	  
	  public void clickLoginButton() {
			elementClick(findLocatorBy(btnLogin));
		}

}
