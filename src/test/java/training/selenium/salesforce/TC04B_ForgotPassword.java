package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC04B_ForgotPassword {

	static WebDriver driver;
	
	public static void launch() {
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);
		driver.get("https://login.salesforce.com/");
	}
	
	public static void loginWithIncorrectData() {
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("123");
		
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("22131");
		
		WebElement login = driver.findElement(By.id("Login"));
		login.click();
		
	}
	public static void main(String[] args) throws InterruptedException {
		launch();
		loginWithIncorrectData();
		
		String expectedoutput = "Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
		String actualoutput = driver.findElement(By.id("error")).getText();
		
		if(actualoutput.equals(expectedoutput)) 
			System.out.println("PASS: Login Error Message displayed");
		else 
			System.out.println("FAIL: Login Error Message not displayed");
		
	}
	
}
