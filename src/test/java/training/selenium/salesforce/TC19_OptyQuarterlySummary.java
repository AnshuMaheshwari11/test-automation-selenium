package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC19_OptyQuarterlySummary {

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
		WebElement opp = driver.findElement(By.xpath("//a[text()='Opportunities']"));
		opp.click();
		
		WebElement page = driver.findElement(By.className("pageType"));
		if(page.getText().equals("Opportunities"))
			System.out.println("PASS: Opportunities page displayed");
		else
			System.out.println("FAIL: Opportunities page not displayed");
	}
	
	public static void quarterlySummary(String value1, String value2) {
		WebElement interval = driver.findElement(By.id("quarter_q"));
		Select options = new Select(interval);
		options.selectByValue(value1);
		
		WebElement include = driver.findElement(By.id("open"));
		options = new Select(include);
		options.selectByValue(value2);
		
		WebElement run = driver.findElement(By.xpath("//input[@value='Run Report']"));
		run.click();
		
		WebElement page = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
		if(page.getText().equals("Opportunity Report"))
			System.out.println("PASS: Opportunities report page with details is displayed.");
		else
			System.out.println("FAIL: Opportunities report page with details not displayed.");
		
		WebElement range = driver.findElement(By.id("quarter_q"));
		options = new Select(range);
		if(options.getFirstSelectedOption().getAttribute("value").equals(value1))
			System.out.println("PASS: Opportunity Report satisfied the interval criteria");
		else
			System.out.println("FAIL: Opportunity Report not satisfied the interval criteria");
		
		 
		WebElement status = driver.findElement(By.id("open"));
		options = new Select(status);
		if(options.getFirstSelectedOption().getAttribute("value").equals(value2))
			System.out.println("PASS: Opportunity Report satisfied the include criteria");
		else
			System.out.println("FAIL: Opportunity Report not satisfied the include criteria");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		opportunitiesTab();
		quarterlySummary("current","all");
	}
}
