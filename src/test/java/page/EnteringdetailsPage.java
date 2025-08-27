package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ObjectRepository.Locators;
import utils.Base;
import utils.Reporter;

public class EnteringdetailsPage {

public EnteringdetailsPage(WebDriver driver,  ExtentTest extTest) {
		
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.extTest = extTest;
	}
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest extTest;
	
	public boolean Enteringdetails(String name,String address,String city, String state,String Zipcode,String creditcardNo,String month,String year,String Nameoncard) {
		driver.findElement(Locators.name).sendKeys(name);
		Base.sleep();
		driver.findElement(Locators.address).sendKeys(address);
		Base.sleep();
		driver.findElement(Locators.City).sendKeys(city);
		Base.sleep();
		driver.findElement(Locators.state).sendKeys(state);
		Base.sleep();
		driver.findElement(Locators.Zip).sendKeys(Zipcode);
		Base.sleep();
		driver.findElement(Locators.credit).sendKeys(creditcardNo);
		Base.sleep();
		driver.findElement(Locators.month).clear();
		driver.findElement(Locators.month).sendKeys(month);
		Base.sleep();
		driver.findElement(Locators.year).clear();
		driver.findElement(Locators.year).sendKeys(year);
		Base.sleep();
		driver.findElement(Locators.nameoncard).sendKeys(Nameoncard);
		Base.sleep();
		driver.findElement(By.id("rememberMe")).click();
		driver.findElement(Locators.confirm).click();
		
		Base.sleep();
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/div/h1")));
			// pass the extent report
			Reporter.generateReport(driver, extTest, Status.PASS, "flight details displayed");
			return true;

		} catch (TimeoutException te) {
			// TODO: handle exception
			Reporter.generateReport(driver, extTest, Status.FAIL, "Failured");
            return false;
		}
		
	}
}
