package training.selenium.salesforce;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC05_UserMenu {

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
		
		WebElement usermenudropdown = driver.findElement(By.id("userNavMenu"));
		if(usermenudropdown.isDisplayed()) 
			System.out.println("PASS: User menu dropdown dispayed");
		else
			System.out.println("FAIL: User menu not displayed");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		usermenu();
		
		WebElement menuitems = driver.findElement(By.cssSelector("#userNav-menuItems"));
		List<WebElement> anchorelements = menuitems.findElements(By.tagName("a"));
			
		String[] expectedoutput = { "My Profile", "My Settings", "Developer Console", 
									"Switch to Lightning Experience", "Logout" };
			
		for(int i=0; i<expectedoutput.length; i++) {
			String actualoutput  = anchorelements.get(i).getText();
	
			if(actualoutput.equals(expectedoutput[i])) 
				System.out.println("PASS: " + expectedoutput[i] + " displayed correctly");
			else
				System.out.println("FAIL: " + expectedoutput[i] + " not displayed correctly");
		}
	}
	
}
