package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC30_ContactsCreateNewViewError {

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
	
	public static void contactsTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Contacts']"));
		tab.click();
		
		try {
			driver.findElement(By.xpath("//h1[text()='Contacts']"));
			System.out.println("PASS: Contacts page displayed");
		}catch(NoSuchElementException e) {
			System.out.println("FAIL: Contacts page not displayed");
		}
	}
	
	public static void createNewViewWithoutName() throws InterruptedException {
		WebElement createnewview = driver.findElement(By.xpath("//a[text()='Create New View']"));
		createnewview.click();
		
		WebElement viewuniqname = driver.findElement(By.id("devname"));
		viewuniqname.sendKeys("EFGH");
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		String errormsg = "Error: You must enter a value";
		WebElement viewname = driver.findElement(By.id("fname"));
		WebElement parent = viewname.findElement(By.xpath("./.."));
		String outputmsg = parent.findElement(By.className("errorMsg")).getText();
		
		if(outputmsg.equals(errormsg))
			System.out.println("PASS: \"" + errormsg + "\" appeared");
		else
			System.out.println("FAIL: \"" + errormsg + "\" not appeared");
		}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		contactsTab();
		createNewViewWithoutName();
	}

}
