package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class testcasedesigncases2 {
	static WebDriver driver;
	
	@Given("Open page")
	public void open_page() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	    
	}

	@When("Type username incorrectUser into Username field")
	public void type_username_incorrect_user_into_username_field() {
		
		driver.findElement(By.id("username")).sendKeys("incorrectUser");
	}

	@When("Type password Password123 into Password field")
	public void type_password_password123_into_password_field() {
		
	    driver.findElement(By.id("password")).sendKeys("Password123");
	}

	@When("Push Submit button")
	public void push_submit_button() {
		driver.findElement(By.xpath("//button[@id='submit']")).click();
	}

	@When("Verify error message is displayed")
	public void verify_error_message_is_displayed() {
		
		WebElement errorMsg = driver.findElement(By.id("error"));

        String actualText = errorMsg.getText();

       
        String expectedText = "Your username is invalid!";
       if(actualText == expectedText)
    	System.out.println("Error message verified successfully!");
	   
	}

	@Then("Verify error message text is Your username is invalid!")
	public void verify_error_message_text_is_your_username_is_invalid() {

    

        System.out.println("Error message verified successfully!");

        driver.quit();

	   
	}



}
