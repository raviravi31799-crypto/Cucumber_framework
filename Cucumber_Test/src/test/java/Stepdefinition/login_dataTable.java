package Stepdefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_dataTable {
	WebDriver driver;
	@Given("the user launches Demoblaze application")
	public void the_user_launches_demoblaze_application() {
		 driver = new ChromeDriver();
		   driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://www.demoblaze.com/index.html");
	
	}

	@When("the user clicks Login")
	public void the_user_clicks_login() {
		 driver.findElement(By.id("login2")).click();
	}
	@When("the user passes valid {string} and valid {string}")
	public void the_user_passes_valid_and_valid(String string, String string2, io.cucumber.datatable.DataTable dataTable) {
	    System.out.println("Credentials entered");
	    List<List<String>>login=dataTable.asLists(String.class);
	    String username=login.get(0).get(0);
	    String password=login.get(0).get(1);
	    driver.findElement(By.id("loginusername")).sendKeys(username);
		driver.findElement(By.id("loginpassword")).sendKeys(password);
	    		
	}

	@When("clicks Login button")
	public void clicks_login_button() {
		driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();
	}

	@Then("the user is logged in to the application successfully.")
	public void the_user_is_logged_in_to_the_application_successfully() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
		String msg=message.getText();
		String msg1="Welcome Admin@5";
		Assert.assertEquals(msg1, msg,"Login successful");
	   
	}


}