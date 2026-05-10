package Extentreports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class extentreport_demo {
	
public static void main(String[]args) {
	ExtentHtmlReporter htmlreporter=new ExtentHtmlReporter("extentReport.html");
	ExtentReports extent=new ExtentReports();
	extent.attachReporter(htmlreporter);
	WebDriver driver=new ChromeDriver();
	ExtentTest test = extent.createTest("Google Search Test");
	try {
		driver.get("https://www.google.com");
		test.pass("Navigated to Google");
	} catch(Exception e) {
		test.fail("Test failed due to exception:"+e.getMessage());
	}
	finally {
		driver.quit();
		extent.flush();//save the report
	}
}
}
