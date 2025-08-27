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

public class SelectionPage {

	public SelectionPage(WebDriver driver,  ExtentTest extTest) {
		
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.extTest = extTest;
	}
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest extTest;
	
	public boolean validateresult(){
		driver.findElement(Locators.departurecity).click();Base.sleep();
		driver.findElement(Locators.city).click();Base.sleep();
		driver.findElement(Locators.destinationcity).click();Base.sleep();
		driver.findElement(Locators.descity).click();Base.sleep();
		driver.findElement(By.xpath("/html/body/div[3]/form/div/input")).click();Base.sleep();
		
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/table/tbody/tr[1]/td[1]/input")));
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
