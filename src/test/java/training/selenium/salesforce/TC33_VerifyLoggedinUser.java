package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC33_VerifyLoggedinUser {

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
	
	public static void homeTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Home']"));
		tab.click();
		
		WebElement username = driver.findElement(By.xpath("//h1[@class='currentStatusUserName']/a"));
		username.click();
		
		WebElement profilepage = driver.findElement(By.xpath("//span[@id='headBreadcrumbNode']/a"));
		if(profilepage.getText().equals("Chatter"))
			System.out.println("PASS: Profile page displayed");
		else
			System.out.println("FAIL: Profile page not displayed");
	}

	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		homeTab();
	}

}
