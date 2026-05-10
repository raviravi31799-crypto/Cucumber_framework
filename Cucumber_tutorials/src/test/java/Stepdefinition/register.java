package Stepdefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class register {
	WebDriver driver;
	@Given("the user is on the home page")
	public void the_user_is_on_the_home_page() {
		 driver = new ChromeDriver();
		   driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://tutorialsninja.com/demo/");
	}

	@When("the user clicks on the My account and selects Register")
	public void the_user_clicks_on_the_my_account_and_selects_register() {
	  driver.findElement(By.xpath("//i[@class='fa fa-user']")).click();
	  driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")).click();
	}

	@When("the user enters required datas and accepts the terms")
	public void the_user_enters_required_datas_and_accepts_the_terms(io.cucumber.datatable.DataTable dataTable) {
	   System.out.println("Enter credentials");
	   List<List<String>>reg=dataTable.asLists(String.class);
	    String firstname=reg.get(0).get(0);
	    String lastname=reg.get(0).get(1);
	    String email=reg.get(0).get(2);
	    String phn=reg.get(0).get(3);
	    String pwd=reg.get(0).get(4);
	    String cpwd=reg.get(0).get(5);
	    driver.findElement(By.id("input-firstname")).sendKeys(firstname);
	    driver.findElement(By.id("input-lastname")).sendKeys(lastname);
	    driver.findElement(By.id("input-email")).sendKeys(email);
	    driver.findElement(By.id("input-telephone")).sendKeys(phn);
	    driver.findElement(By.id("input-password")).sendKeys(pwd);
	    driver.findElement(By.id("input-confirm")).sendKeys(cpwd);
	    driver.findElement(By.name("agree")).click();
	   }

	@Then("the user should be able to create the account with a message")
	public void the_user_should_be_able_to_create_the_account_with_a_message(io.cucumber.datatable.DataTable dataTable) {
	     driver.findElement(By.className("btn-primary")).click();
	   String msg= driver.findElement(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']")).getText();
	     Assert.assertEquals(msg, "Your Account Has Been Created!");
	}
	@After
	public void close() {
		driver.quit();
	}



}
