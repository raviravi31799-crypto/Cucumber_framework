package Stepdefinition;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Scenariooutlinedefinition {
	WebDriver driver;
	@Given("the user launches the  application home page")
	public void the_user_launches_the_application_home_page() {
		 driver = new ChromeDriver();
		   driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://www.demoblaze.com/index.html");
	}

	@When("the user clicks on the login hyperlink")
	public void the_user_clicks_on_the_login_hyperlink() {
		 driver.findElement(By.id("login2")).click();
		   
	}

	@When("the user enters invalid {string}  and invalid {string}")
	public void the_user_enters_invalid_and_invalid(String username, String password) {
		driver.findElement(By.id("loginusername")).sendKeys(username);
		driver.findElement(By.id("loginpassword")).sendKeys(password);
	}

	@When("clicks on the login button")
	public void clicks_on_the_login_button() {
		driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();

	}
    
	
	
	@Then("the user receives an \"\"User does not exist.{string}")
	public void the_user_receives_an_user_does_not_exist(String alert_message) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert=driver.switchTo().alert();
		String msg=alert.getText();
		String msg1="User does not exist.";
		alert.accept();
		Assert.assertEquals(msg1, msg,"Login failed");
		}
	
 
	

	@Then("the user receives an \"\"Wrong password.{string}")
	public void the_user_receives_an_wrong_password(String alert_message) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert=driver.switchTo().alert();
		String msg=alert.getText();
		String msg1="Wrong password.";
		alert.accept();
		Assert.assertEquals(msg1, msg,"Login failed");
		}
 
	

	@Then("the user receives an \"\"Please fill out Username and Password.{string}")
	public void the_user_receives_an_please_fill_out_username_and_password(String alert_message) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.alertIsPresent());
		Alert alert=driver.switchTo().alert();
		String msg=alert.getText();
		String msg1="Please fill out Username and Password.";
		alert.accept();
		Assert.assertEquals(msg1, msg,"Login failed");
		}
 
	}



