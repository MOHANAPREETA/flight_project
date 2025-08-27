package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.ChooseflightPage;
import page.EnteringdetailsPage;
import page.SelectionPage;
import page.ValidatePage;
import utils.ReadExcel;

public class flightbookingdefinitions {

	SelectionPage select;
	ChooseflightPage choose;
	EnteringdetailsPage details;
	ValidatePage validate;

	WebDriver driver = Hooks.driver;
	ExtentTest extTest = Hooks.extTest;
	
	static String[][] excelData;
	


	@Given("the user is on welcomepage")
	public void the_user_is_on_welcomepage() {
		String expRes = "https://blazedemo.com/";
		String actRes = driver.getCurrentUrl();
		Assert.assertEquals(actRes, expRes);
		
		if(excelData==null) {
			excelData=ReadExcel.readData();
		}
	}

	@Given("the user selects the departurecity and destinationcity and clicks findflights button")
	public void the_user_selects_the_departurecity_and_destinationcity_and_clicks_findflights_button() {
		select = new SelectionPage(driver, extTest);
		boolean actRes = select.validateresult();
		Assert.assertTrue(actRes);

	}

	@Given("the user chooses the flight")
	public void the_user_chooses_the_flight() {
		choose = new ChooseflightPage(driver, extTest);
		boolean actRes = choose.selectflight();
		Assert.assertTrue(actRes);

	}

	@When("the user enter details name as {string},address as {string},city as {string},state as {string},zipcode as {string},creditcardno as {string},month as {string},year as {string} and Nameoncard as {string} from Excel and clicks purchaseFlight icon")
	public void the_user_validates_the_flightinfo_and_enter_details_name_as_name_address_as_city_as_state_as_zipcode_as_creditcardno_as_month_as_year_as_and_nameoncard_as_from_excel_and_clicks_purchase_flight_icon(String name,String address,String city, String state,String Zipcode,String creditcardNo,String month,String year,String Nameoncard) {
		int row=Hooks.currentrow;
		name = excelData[row][0];
		address=excelData[row][1];
		city=excelData[row][2];
		state=excelData[row][3];
		Zipcode=excelData[row][4];
		creditcardNo=excelData[row][5];
		month=excelData[row][6];
		year=excelData[row][7];
		Nameoncard=excelData[row][8];
		
		
		details = new EnteringdetailsPage(driver, extTest);
		boolean actRes = details.Enteringdetails(name,address,city,state,Zipcode,creditcardNo,month,year,Nameoncard);
		Assert.assertTrue(actRes);

	}
	@Then("the user clicks the Traveltheworld icon and validates the welcome page")
	public void the_user_clicks_the_traveltheworld_icon_and_validates_the_welcome_page() {
         validate=new ValidatePage(driver, extTest);
         boolean actRes = validate.validatePage();
 		Assert.assertTrue(actRes);
         
	}

	
}
