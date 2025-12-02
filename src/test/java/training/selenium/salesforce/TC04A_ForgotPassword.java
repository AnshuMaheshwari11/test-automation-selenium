package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC04A_ForgotPassword {

	static WebDriver driver;
	
	public static void launch() {
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--Start-maximized");
		driver = new ChromeDriver(options);
		driver.get("https://login.salesforce.com/");
	}
	
	public static void forgotPassword() {
		WebElement forgotpwd = driver.findElement(By.id("forgot_password_link"));
		forgotpwd.click();
	
		if(driver.getTitle().equals("Reset Your Password | Salesforce"))
			System.out.println("PASS: Reset your password page displayed");
		else
			System.out.println("FAIL: Reset your password page not displayed");
	}
	
	public static void resetPassword() {
			WebElement username = driver.findElement(By.id("un"));
			username.sendKeys("anshumalan751@agentforce.com");
			
			WebElement continuebutton = driver.findElement(By.id("continue"));
			continuebutton.click();	

			if(driver.getTitle().equals("Check Your Email | Salesforce"))
				System.out.println("PASS: Check your email page displayed");
			else
				System.out.println("FAIL: Check your email page not displayed");
	}
	
	public static void main(String[] args) {
		launch();
		forgotPassword();
		resetPassword();
	}
	
}
