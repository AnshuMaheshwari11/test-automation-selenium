package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC09_Logout {
	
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
	
	public static void usermenu() {	
		WebElement usermenu = driver.findElement(By.id("userNavButton"));
		usermenu.click();
	}

	public static void logout() throws InterruptedException {	
		WebElement myprofile = driver.findElement(By.xpath("//a[text()='Logout']"));
		myprofile.click();
		Thread.sleep(5000);
		
		if(driver.getTitle().contains("Login | Salesforce"))
			System.out.println("PASS: Salesforce page open");
		else
			System.out.println("FAIL: Salesforce page not open");
		
	}
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		usermenu();
		logout();
	}

}
