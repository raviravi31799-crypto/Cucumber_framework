package Stepdefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Cart {
	WebDriver driver;
	@Given("the user launched the application")
	public void the_user_launched_the_application() {
		 driver = new ChromeDriver();
		   driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://tutorialsninja.com/demo/");
	}

	@When("the user enters the valid keyword in search bar")
	public void the_user_enters_the_valid_keyword_in_search_bar(io.cucumber.datatable.DataTable dataTable) {
		System.out.println("Enter keyword");
		   List<List<String>>reg=dataTable.asLists(String.class);
		    String keyword1=reg.get(0).get(0);
		    String word2=reg.get(1).get(0);
		    driver.findElement(By.className("form-control input-lg")).sendKeys(keyword1);
	}

	@Then("user is able to view and add the product to cart successfully")
	public void user_is_able_to_view_and_add_the_product_to_cart_successfully() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}



}
