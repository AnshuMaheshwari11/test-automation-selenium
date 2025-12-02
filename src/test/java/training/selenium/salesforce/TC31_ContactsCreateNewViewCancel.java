package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC31_ContactsCreateNewViewCancel {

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
	
	public static void CancelView() {
		WebElement createnewview = driver.findElement(By.xpath("//a[text()='Create New View']"));
		createnewview.click();
		
		String inputstr = "ABCD";
		WebElement viewname = driver.findElement(By.id("fname"));
		viewname.sendKeys(inputstr);
		
		WebElement viewuniqname = driver.findElement(By.id("devname"));
		viewuniqname.sendKeys("EFGH");
		
		WebElement cancel = driver.findElement(By.name("cancel"));
		cancel.click();
		
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
	
		try{
			viewdropdown.selectByVisibleText(inputstr);
			System.out.println("FAIL: Create New View not cancelled");
		}catch(NoSuchElementException e) {
			System.out.println("PASS: New View cancelled");
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		contactsTab();
		CancelView();
	}

}
