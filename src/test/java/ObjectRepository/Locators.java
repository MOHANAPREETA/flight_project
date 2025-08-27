package ObjectRepository;

import org.openqa.selenium.By;

public class Locators {
	public static By departurecity=By.name("fromPort");
	public static By city=By.xpath("//option[text()='Boston']");
	public static By destinationcity=By.name("toPort");
	public static By descity=By.xpath("//option[text()='London']");
	public static By choose=By.xpath("/html/body/div[2]/table/tbody/tr[5]/td[1]/input");
	public static By name=By.id("inputName");
	public static By address=By.id("address");
	public static By City=By.id("city");
	public static By state=By.id("state");
	public static By Zip=By.id("zipCode");
	public static By credit=By.id("creditCardNumber");
	public static By month=By.id("creditCardMonth");
	public static By year=By.id("creditCardYear");
	public static By nameoncard=By.id("nameOnCard");
	public static By confirm=By.xpath("/html/body/div[2]/form/div[11]/div/input");
	public static By travel=By.xpath("/html/body/div[1]/div/div/a[2]");
	

}
