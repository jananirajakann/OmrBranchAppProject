
package com.omrbranch.reports;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class Reporting extends BaseClass {

	public static void generateJvmReport(String jsonFile) throws FileNotFoundException, IOException {
		File file = new File(getProjectPath() + getPropertFileValue("jvmReportPath"));
		Configuration configuration = new Configuration(file, "OMRBranch Hotel APP  Project");

		configuration.addClassifications("Device Name", getPropertFileValue("deviceName"));
		configuration.addClassifications("Mobile Device", getPropertFileValue("platformName"));
		configuration.addClassifications("Android Version", getPropertFileValue("platformVersion"));
		configuration.addClassifications("App Package", getPropertFileValue("appPackage"));
		configuration.addClassifications("App Activity", getPropertFileValue("appActivity"));
		configuration.addClassifications("Sprint", "34");

		List<String> jsonFiles = new ArrayList<String>();
		jsonFiles.add(jsonFile);
		ReportBuilder builder = new ReportBuilder(jsonFiles, configuration);

		builder.generateReports();

	}

}

