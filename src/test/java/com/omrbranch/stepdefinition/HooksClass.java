package com.omrbranch.stepdefinition;

import java.io.FileNotFoundException;
import java.io.IOException;

import com.omrbranch.baseclass.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class HooksClass extends BaseClass {
	@Before
	public void beforeScenario() throws FileNotFoundException, IOException {
		launchApp(getPropertFileValue("deviceName"), getPropertFileValue("platformName"),getPropertFileValue("platformVersion"), getPropertFileValue("appPackage"), getPropertFileValue("appActivity"), getPropertFileValue("automationName"));
		implicitWait();
	}
@After
public void afterScenarion(Scenario scenario) {
	scenario.attach(screenshot(),"images/png","Every scenario");
}
}
