package com.tau.steps;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Steps {
	
	WebDriver driver;

	@Given("User in login page")
	public void user_in_login_page() {
		 WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver(); 
	    driver.get("https://parabank.parasoft.com/parabank/index.htm");
	}

	@When("User entered valid {string} and {string} credentioals")
	public void user_entered_valid_credentioals(String username,String password) {
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.name("username")).submit();	
	}
	@When("User entered valid credentioals")
	public void user_entered_valid_credentioals(DataTable table) {
		List<String> loginform = table.asList();
		driver.findElement(By.name("username")).sendKeys(loginform.get(0));
		driver.findElement(By.name("password")).sendKeys(loginform.get(1));
		driver.findElement(By.name("username")).submit();	
	}
	@Then("User should taken to the overview page")
	public void user_should_taken_to_the_overview_page() {
	  
		driver.findElement(By.xpath("//*[@id=\"showOverview\"]/h1")).isDisplayed();
		driver.findElement(By.linkText("Log Out"));
	}
}
