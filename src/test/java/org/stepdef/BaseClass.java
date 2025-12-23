package org.stepdef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void browserLaunch() {
		
		driver=new ChromeDriver();
		System.out.println("2nd update");
		

	}
	public static void enterUrl(String value) {
		
		driver.get(value);

	}
	
	public static void sendValues(WebElement element, String value) {
		
		element.sendKeys(value);

	}
	public static void clickbtn(WebElement element) {
		
		
		element.click();
	}
	public static void closethebrowser() {
		driver.close();

	}
	
	

}
