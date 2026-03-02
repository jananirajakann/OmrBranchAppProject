package com.omrbranch.baseclass;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.MouseButton;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import net.bytebuddy.agent.builder.AgentBuilder.InitializationStrategy.SelfInjection.Split;

public class BaseClass {
	public static WebDriver driver;
	Alert alert;
	Select select;
	public AndroidDriver androidDriver;
	//public AndroidDriver androidDriver;
	public static String getProjectPath() {
		String path = System.getProperty("user.dir");
		return path;
	}

	public static String getPropertFileValue(String key) throws FileNotFoundException, IOException {
		Properties properties = new Properties();
		properties.load(new FileInputStream(getProjectPath() + "\\config\\config.properties"));
		Object object = properties.get(key);
		String value = (String) object;
		return value;

	}
	
	public void launchApp(String deviceName, String platformName, String platformVersion, String appPackage,
		String appActivity, String automationName) {
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("appium:deviceName", deviceName);
		capabilities.setCapability("appium:platformName", platformName);
		capabilities.setCapability("appium:platformVersion", platformVersion);
		capabilities.setCapability("appium:appPackage", appPackage);
		capabilities.setCapability("appium:appActivity", appActivity);
		capabilities.setCapability("appium:automationName", automationName);
	//	driver = new AppiumDriver(capabilities);
		this.driver = new AndroidDriver(capabilities);
 		androidDriver = (AndroidDriver) driver;
	}
	
	
	
	 public void chromeDriver() { 
		 driver=new ChromeDriver();
		 
	 }
	 public void enterApplnUrl(String url) {
			driver.get(url);
		}
	 
	 public void maximizeWindow() {
			driver.manage().window().maximize();
		}
	public void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	}

	public void implicitWait(int secs) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
	}

	public void elementSendKeys(WebElement element, String data) {
		visibilityOfElement(element);
		element.sendKeys(data);
	}

	public void elementClick(WebElement element) {
		visibilityOfElement(element);
		element.click();
	}
	public void elementClicks(WebElement elements) {
		visibilityOfElement(elements);
		elements.click();
	}

	public void selectDropdownOption(List<WebElement>elements, String expOption) {
		for(WebElement webElement:elements) {
			String text=webElement.getText();
			if(text.equals(expOption)) {
				elementClick(webElement);
				break;
			}
		}
		
    }
	public void elementClear(WebElement element) {
		visibilityOfElement(element);
		element.clear();
	}

	public String elementGetText(WebElement element) {
		visibilityOfElement(element);
		String text = element.getText();
		return text;
	}

	public String elementGetPropertyValue(WebElement element) {
		visibilityOfElement(element);
		String domProperty = element.getDomProperty("value");
		return domProperty;

	}

	public String elementGetPropertyValue(WebElement element, String attributeName) {
		visibilityOfElement(element);
		String domProperty = element.getDomProperty(attributeName);
		return domProperty;

	}

	public WebElement findLocatorBy(By by) {
		WebElement element = driver.findElement(by);
		return element;

	}

	public List<WebElement> findLocatorsBy(By by) {
		List<WebElement> elements = driver.findElements(by);
		return elements;
	}

	public Dimension getDimension() {
		Dimension size = driver.manage().window().getSize();
		return size;

	}
	public void ClickOk() {
		 alert = driver.switchTo().alert();
		alert.accept();
	}
	//10
	public void ClickDismiss() {
		 alert = driver.switchTo().alert();
		alert.dismiss();
	}

	public int getWidth() {
		int width = getDimension().getWidth();
		return width;

	}
	public void selectOptionByText(WebElement element, String text) {
		visibilityOfElement(element);
		select = new Select(element);
		select.selectByVisibleText(text);
	}
	public int getHeight() {
		int height = getDimension().getHeight();
		return height;
	}

	public int findCenterX() {
		int centerX = getWidth() / 2;
		return centerX;
	}

	public int findStartY() {
		int startY = (int) (getHeight() * 0.80);
		return startY;

	}

	public int findEndY() {
		int endY = (int) (getHeight() * 0.20);
		return endY;
	}
	
	public byte[] screenshot() {
		TakesScreenshot takescreenshot=(TakesScreenshot)driver;
		byte[] b=takescreenshot.getScreenshotAs(OutputType.BYTES);
		return b;
	}

	public void swipe() {
		int centerX = findCenterX();
		int startY = findStartY();
		int endY = findEndY();

		PointerInput pointerInput = new PointerInput(Kind.TOUCH, "finger1");

		Sequence sequence = new Sequence(pointerInput, 1);
		sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(0), Origin.viewport(), centerX, startY));
		sequence.addAction(pointerInput.createPointerDown(MouseButton.LEFT.asArg()));
		sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(1), Origin.viewport(), centerX, endY));
		sequence.addAction(pointerInput.createPointerUp(MouseButton.LEFT.asArg()));

		List<Sequence> asList = Arrays.asList(sequence);
		RemoteWebDriver remoteWebDriver = (RemoteWebDriver) driver;
		remoteWebDriver.perform(asList);

	}

	public void swipeToElement(By by) {
		implicitWait(5);
		List<WebElement> elements = findLocatorsBy(by);
		while (elements.size() == 0) {
			swipe();
			elements = findLocatorsBy(by);

		}
		implicitWait();

	}

	public void visibilityOfElement(WebElement element) {
		WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(60));
		driverWait.until(ExpectedConditions.visibilityOf(element));

	}
	public String contexttype() {
		String context = androidDriver.getContext();
		return context;
	}
	
	public Set<String> setHandles() {
		Set<String> contextHandles = androidDriver.getContextHandles();
		return contextHandles;

	}
	
	public void switchWindow() {
		
		if (androidDriver == null) {
	        System.err.println("❌ androidDriver is null. Skipping context switch.");
	        return;
	    }
	        
		String context = androidDriver.getContext();
		Set<String> contextHandles = androidDriver.getContextHandles();
		System.out.println(contextHandles);
		androidDriver=(AndroidDriver) driver;
		for (String eachView1 : contextHandles) {
			if(!context.equals(eachView1)) {
				androidDriver.context(eachView1);
			}
			
		}
			}
		
		
	
	public void elementSendKeysEnter(WebElement element, String data) {
		visibilityOfElement(element);
			element.sendKeys(data, Keys.ENTER);
		}
		
	public static String Splitmethod(WebElement element,String orderId) {
		
		 orderId = element.getText();
		
		String[] bookings = orderId.split("#");
		 
		 String res="";
		 for(int i=0;i<bookings.length;i++) {
			 res=bookings[1];
		 }
		 
		 String[] split = res.split(" ");
		 String res1="";
		 for(int i=0;i<split.length;i++) {
			 res1=split[0];
		 }
		return res1;

	}
	
	public static String SplitmethodForFrstIndex(WebElement element,String orderId1) {
		 orderId1 = element.getText();
		
		String[] bookings = orderId1.split("#");
		 
		 String res="";
		 for(int i=0;i<bookings.length;i++) {
			 res=bookings[1];
		 }
		return res;
		 
		 
		 

	}
	public void closeApp() {
		driver.quit();
	}


}
