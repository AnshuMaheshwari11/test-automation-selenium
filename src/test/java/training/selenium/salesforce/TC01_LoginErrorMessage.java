package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC01_LoginErrorMessage {

	static WebDriver driver;
	
	public static void launch() {
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);	
		driver.get("https://login.salesforce.com/");
		
		if(driver.getTitle().contains("Login | Salesforce"))
			System.out.println("PASS: Salesforce page open");
		else
			System.out.println("FAIL: Salesforce page not open");
	}
	
	public static void loginWithoutPassword() {
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("anshumalani751@agentforce.com");
			
		WebElement password = driver.findElement(By.id("password"));
		password.clear(); 
				
		WebElement login = driver.findElement(By.id("Login"));
		login.click();
	}
	
	public static void main(String[] args) {
		launch();
		loginWithoutPassword();
		
		String expectedoutput = "Error: Please enter your password.";
		String actualoutput = driver.findElement(By.id("error")).getText();
		
		if(actualoutput.equals(expectedoutput))
			System.out.println("PASS: Login Error Message displayed");
		else
			System.out.println("FAIL: Login Error Message not displayed");
	}
	
}
