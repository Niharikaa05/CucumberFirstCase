package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class testcasedesignsteps {

static WebDriver driver;

@Given("User should Open chrome browser")
public void user_should_open_chrome_browser() {
    
    
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    
    
    
}

@When("user should enter Url in Browser")
public void user_should_enter_url_in_browser() {
    
	driver.get("https://practicetestautomation.com/practice-test-login/");
}

@When("User should navigate the home page")
public void user_should_navigate_the_home_page() {
    
    
    String HomePage = driver.getTitle();
    System.out.println(HomePage);
    
}

@When("Enter username and password in Edit Box")
public void enter_username_and_password_in_edit_box() {
    
    
    driver.findElement(By.id("username")).sendKeys("student");
    driver.findElement(By.id("password")).sendKeys("Password123");
}

@When("Click on login PushButton")
public void click_on_login_push_button() {
	driver.findElement(By.xpath("//button[@id='submit']")).click();
}

@Then("Message is displayed and login is successfully")
public void message_is_displayed_and_login_is_successfully() {
    driver.quit();
}



}
