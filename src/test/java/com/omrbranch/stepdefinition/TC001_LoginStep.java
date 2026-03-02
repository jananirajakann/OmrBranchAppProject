package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.objectmanager.PageObjectManager;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TC001_LoginStep {
	
	PageObjectManager pom=new PageObjectManager();
	

	@Given("User is on the OMR Branch hotel page")
	public void userIsOnTheOMRBranchHotelPage() {
		
	}
	@When("User enter {string} and {string} and click login")
	public void userEnterAndAndClickLogin(String userName, String passWord) {
		pom.getLoginPage().Login(userName, passWord);
		
		
	}
	@Then("User should verify success message after login {string}")
	public void userShouldVerifySuccessMessageAfterLogin(String expLoginMessageText) {
		String[] split = expLoginMessageText.split(" ");

		String actLoginMessageText = pom.getExploreHotelPage().getLoginSuccessMessageText();
		for (String eachText : split) {
			boolean b = actLoginMessageText.contains(eachText);
			Assert.assertTrue("verify Login Message", b);
																																						
			
		}

	}

	

	@When("User click on login button")
	public void userClickOnLoginButton() {
		pom.getLoginPage().clickLoginButton();

	}
	

	@Then("User should verify error message after login \"Please enter your registered Email Address'")
	public void userShouldVerifyErrorMessageAfterLoginPleaseEnterYourRegisteredEmailAddress() {
		pom.getLoginPage().clickLoginButton();

	}


	@When("User enter {string} and {string}")
	public void userEnterAnd(String userName, String passWord) {
		pom.getLoginPage().Login(userName, passWord);

	}
	@Then("User should verify error message after login {string}")
	public void userShouldVerifyErrorMessageAfterLogin(String expErrorMessageText) {
	String actLoginMessageText = pom.getLoginPage().getLoginErrorMessageText();
			boolean b = actLoginMessageText.contains(expErrorMessageText);
			Assert.assertTrue("verify Login Message", b);
																																						
			
		
																																						
			
		}
	}













	
	







