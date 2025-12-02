package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC18_StuckOpportunities {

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
	
	public static void stuckOpty() {
		WebElement opp = driver.findElement(By.xpath("//a[text()='Stuck Opportunities']"));
		opp.click();
		WebElement page = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
		
		if(page.getText().equals("Stuck Opportunities"))
			System.out.println("PASS: Stuck Opportunities report page with details is displayed.");
		else
			System.out.println("FAIL: Stuck Opportunities report page with details not displayed.");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		opportunitiesTab();
		stuckOpty();
	}
}
