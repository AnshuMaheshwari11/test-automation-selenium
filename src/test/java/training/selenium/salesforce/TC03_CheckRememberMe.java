package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC03_CheckRememberMe {
	
	static WebDriver driver;
	
	public static void launch() {	
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);	
		driver.get("https://login.salesforce.com/");
	}
	
	public static void loginWithRememberMe() throws InterruptedException {
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("anshumalani751@agentforce.com");
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("SanDiego@123");
		
		WebElement rem = driver.findElement(By.id("rememberUn"));
		rem.click();
		WebElement login = driver.findElement(By.id("Login"));
		login.click();
		
		WebElement code = driver.findElement(By.id("emc"));
		code.click();
		Thread.sleep(20000);
		WebElement verify = driver.findElement(By.id("save"));
		verify.click();
	}
	 
	public static void logout() throws InterruptedException {
		WebElement usermenu = driver.findElement(By.id("userNavButton"));
		usermenu.click();
	
		WebElement logout = driver.findElement(By.xpath("//a[text()='Logout']"));
		logout.click();
		Thread.sleep(5000);
		
		if(driver.getTitle().contains("Login | Salesforce"))
			System.out.println("PASS: Salesforce page open");
		else
			System.out.println("FAIL: Salesforce page not open");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		loginWithRememberMe();
		logout();
		Thread.sleep(3000);
		
		String expectedoutput = "anshumalani751@agentforce.com";
		//String actualoutput = driver.findElement(By.cssSelector("#idcard-identity")).getText();
		String actualoutput = driver.findElement(By.id("idcard-identity")).getText();
		WebElement rem = driver.findElement(By.id("rememberUn"));
		
		if(actualoutput.equals(expectedoutput) && rem.isSelected())
			System.out.println("PASS: Remember me checked and Username displayed");
		else
			System.out.println("FAIL: Username not displayed and/or Remember me not checked");
	}

}
