package Stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_headerdatatable {
     WebDriver driver;
	@Given("the user launches the demoblaze application")
	public void the_user_launches_the_demoblaze_application() {
		   driver = new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		   driver.get("https://www.demoblaze.com/index.html");
	}

	@When("user clicks login link")
	public void user_clicks_login_link() {
		driver.findElement(By.id("login2")).click();
	}

	@Then("enters the invalid datas and receives an alert")
	public void enters_the_invalid_datas_and_receives_an_alert(io.cucumber.datatable.DataTable dataTable) {
	   
	}


}
