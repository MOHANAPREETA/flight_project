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

public class ChooseflightPage {

public ChooseflightPage(WebDriver driver,  ExtentTest extTest) {
		
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.extTest = extTest;
	}
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest extTest;
	
	public boolean selectflight(){
		driver.findElement(Locators.choose).click();	
		Base.sleep();
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputName")));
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
