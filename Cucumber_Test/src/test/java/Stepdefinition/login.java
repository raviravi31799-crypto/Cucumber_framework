package Stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login {
	
	WebDriver driver;
	 @BeforeMethod
	  public void beforeTest() {
		   driver = new ChromeDriver();
		   driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  
	  }
	@Given("the user launches the  application")
	public void the_user_launches_the_application() {
	     driver.get("https://www.demoblaze.com/index.html");
	  
	}

	@When("the user clicks on the login link")
	public void the_user_clicks_on_the_login_link() {
		 driver.findElement(By.id("login2")).click();
	   
	}
	@When("the user enters valid username  and valid password")
	public void the_user_enters_valid_username_and_valid_password() {
	    
        driver.findElement(By.id("loginusername")).sendKeys("Admin@5");
		driver.findElement(By.id("loginpassword")).sendKeys("12345");
	   
	}

	@When("the user clicks on the login button")
	public void the_user_clicks_on_the_login_button() {
		driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();
	   
	}


	@Then("the user should be able to login successfully and the Welcome message with username should be appeared")
	public void the_user_should_be_able_to_login_successfully_and_the_welcome_message_with_username_should_be_appeared() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
		String msg=message.getText();
		String msg1="Welcome Admin@5";
		Assert.assertEquals(msg1, msg,"Login successful");
	   
	}
	@AfterMethod
	  public void afterMethod() {
		  driver.quit();
		  System.out.println("End the test");
	  }



}
