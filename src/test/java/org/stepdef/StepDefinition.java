package org.stepdef;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {
	
	@Given("when user launches browser")
	public void whenUserLaunchesBrowser() {
		
		browserLaunch();
		
	}
	@When("user enters valid url")
	public void userEntersValidUrl() {
		
		enterUrl("https://www.facebook.com/");
	    
	}

	@When("user enters valid username and valid password")
	public void userEntersValidUsernameAndValidPassword() {
	    
		LoginPojoClass l=new LoginPojoClass();
		sendValues(l.getUsername(), "12345678");
		sendValues(l.getPassword(), "qwerty");
	}

	@Then("user clicks login and closes the browser")
	public void userClicksLoginAndClosesTheBrowser() {
	    LoginPojoClass l=new LoginPojoClass();
	    clickbtn(l.getLogin());
	    
	}
	@When("user enters valid {string} and valid {string}")
	public void user_enters_valid_and_valid(String username, String password) {
		LoginPojoClass l=new LoginPojoClass();
		sendValues(l.getUsername(), username);
		sendValues(l.getPassword(), password);
		
	}
	@When("user enters valid username and invalid password")
	public void user_enters_valid_username_and_invalid_password() {
	   
	}

	@When("user enters invalid username and valid password")
	public void user_enters_invalid_username_and_valid_password() {
	   
	}
	@Given("when user launches amazon browser")
	public void when_user_launches_amazon_browser() {
		driver=new ChromeDriver();
	   driver.get("https://www.amazon.in/");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@When("user searches the product and click the product")
	public void user_searches_the_product_and_click_the_product(io.cucumber.datatable.DataTable d) {
		
		WebElement element = driver.findElement(By.id("twotabsearchtextbox"));
	     List<String> list = d.asList();
	     String value = list.get(1);
	    sendValues(element, value);
	    WebElement clk = driver.findElement(By.xpath("//input[@type='submit']"));
		clickbtn(clk);
	}


	@Then("user closes the browser")
	public void user_closes_the_browser() {
	    driver.close();
	}
	@When("user searches the products and click the product")
	public void user_searches_the_products_and_click_the_product(io.cucumber.datatable.DataTable d) {		
	  
		WebElement element = driver.findElement(By.id("twotabsearchtextbox"));
		List<List<String>> lists = d.asLists();
		String value = lists.get(1).get(2);
		sendValues(element, value);
		WebElement clk = driver.findElement(By.xpath("//input[@type='submit']"));
		clickbtn(clk);
		
		
	}
	@When("user searches the products and clicks the product")
	public void user_searches_the_products_and_clicks_the_product(io.cucumber.datatable.DataTable d) {
		WebElement element = driver.findElement(By.id("twotabsearchtextbox"));
		
		List<Map<String, String>> asMaps = d.asMaps();
		String value = asMaps.get(1).get("tv");
		sendValues(element, value);
		WebElement clk = driver.findElement(By.xpath("//input[@type='submit']"));
		clickbtn(clk);
	
	}
	



}
