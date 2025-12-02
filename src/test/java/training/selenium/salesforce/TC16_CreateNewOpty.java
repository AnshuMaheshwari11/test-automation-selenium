package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC16_CreateNewOpty {

	static WebDriver driver;
	
	public static void launch() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);	
		driver.get("https://login.salesforce.com/");
	}
	
	public static void login() throws InterruptedException {
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("anshumalani751@agentforce.com");
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("SanDiego@123");
		
		WebElement login = driver.findElement(By.id("Login"));
		login.click();
		
		WebElement code = driver.findElement(By.id("emc"));
		code.click();
		Thread.sleep(20000);
		WebElement verify = driver.findElement(By.id("save"));
		verify.click();
	}

	public static void opportunitiesTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Opportunities']"));
		tab.click();
		
		WebElement page = driver.findElement(By.className("pageType"));
		if(page.getText().equals("Opportunities"))
			System.out.println("PASS: Opportunities page displayed");
		else
			System.out.println("FAIL: Opportunities page not displayed");
	}
	
	public static void newOpty() {
		WebElement newbtn = driver.findElement(By.xpath("//input[@name='new']"));
		newbtn.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains("New Opportunity"))
			System.out.println("PASS: New Oppurtunity edit page is displayed");
		else
			System.out.println("FAIL: New Oppurtunity edit page not displayed");
	}
	
	public static void createOpty() {
		String name = "Lion King";
		WebElement optyname = driver.findElement(By.id("opp3"));
		optyname.sendKeys(name);
			
		WebElement accname = driver.findElement(By.id("opp4"));
		accname.sendKeys("AM 1");
		
		WebElement leadsource = driver.findElement(By.name("opp6"));
		Select lsoption = new Select(leadsource);
		lsoption.selectByVisibleText("Phone Inquiry");
		
		WebElement closedate = driver.findElement(By.id("opp9"));
		closedate.click();
		WebElement calToday = driver.findElement(By.className("calToday"));
		calToday.click();
		
		WebElement stage = driver.findElement(By.name("opp11"));
		Select option = new Select(stage);
		option.selectByValue("Needs Analysis");
			
		WebElement probability = driver.findElement(By.id("opp12"));
		probability.clear();
		probability.sendKeys("10");
		
		WebElement campaignsrc = driver.findElement(By.id("opp17"));
		campaignsrc.sendKeys("user");
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains(name))
			System.out.println("PASS: \"" + name + "\" Oppurtunity page displayed");
		else
			System.out.println("FAIL: \"" + name + "\" Oppurtunity page not displayed");
		
		WebElement verifyname = driver.findElement(By.id("opp3_ileinner"));
		if(verifyname.getText().contains(name))
			System.out.println("PASS: New Opportunity name detail displayed");
		else
			System.out.println("FAIL: New Opportunity name detail not displayed");
		
		WebElement verifyaccname = driver.findElement(By.xpath("//div[@id='opp4_ileinner']/a"));
		if(verifyaccname.getText().contains("AM 1"))
			System.out.println("PASS: New Account name detail displayed");
		else
			System.out.println("FAIL: New Account name detail not displayed");
		
	}
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		opportunitiesTab();
		newOpty();
		createOpty();
	}

}
