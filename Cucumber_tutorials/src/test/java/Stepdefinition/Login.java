package Stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class Login {
	WebDriver driver;
	@Given("the user launches the application")
	public void the_user_launches_the_application() {
		 driver = new ChromeDriver();
		   driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://tutorialsninja.com/demo/");
	}

	@When("the user clicks on the My account and chooses Login")
	public void the_user_clicks_on_the_my_account_and_chooses_login() {
		 driver.findElement(By.xpath("//i[@class='fa fa-user']")).click();
		  driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")).click();
		}
	

	@When("the user enters valid {string} and {string}")
	public void the_user_enters_valid_and(String username, String password) {
	    
	   driver.findElement(By.id("input-email")).sendKeys(username);
	   driver.findElement(By.id("input-password")).sendKeys(password);
	}

	@Then("the user should be logged in sucessfully")
	public void the_user_should_be_logged_in_sucessfully() {
	    driver.findElement(By.className("btn-primary")).click();
	    driver.findElement(By.xpath("//i[@class='fa fa-user']")).click();
	  /*  driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")).click();
	   String logout= driver.findElement(By.xpath("//h1[normalize-space()='Account Logout']")).getText();
	    Assert.assertEquals(logout, "Account Logout");*/
	}
	@After
	public void teardown() {
		driver.quit();
	}


}
