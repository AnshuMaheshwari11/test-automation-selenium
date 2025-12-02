package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC08_DevelopersConsole {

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
	
	public static void developerConsole() throws InterruptedException {
		WebElement devconsole = driver.findElement(By.xpath("//a[text()='Developer Console']"));
		devconsole.click();
		
		for(String windowhndl : driver.getWindowHandles()) {
			driver.switchTo().window(windowhndl);
		}
		
		String expectedtitle = "Developer Console" ;
		if(driver.getTitle().equals(expectedtitle)) 
			System.out.println("PASS: salesforce.com Developer Console window is displayed");
		else
			System.out.println("FAIL: salesforce.com Developer Console window not displayed");
		
		Thread.sleep(15000);
		driver.close();
		
		try {
			driver.getWindowHandle();
			System.out.println("FAIL: salesforce.com Developer Console window not closed");
		}catch(NoSuchWindowException e) {
			System.out.println("PASS: salesforce.com Developer Console window closed");
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		usermenu();
		developerConsole();
	}

}
