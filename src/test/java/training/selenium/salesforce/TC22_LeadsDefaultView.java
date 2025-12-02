package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC22_LeadsDefaultView {

	static WebDriver driver;
	static boolean firstlogin = true;
	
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
		
		if(firstlogin) {
			WebElement code = driver.findElement(By.id("emc"));
			code.click();
			Thread.sleep(20000);
			WebElement verify = driver.findElement(By.id("save"));
			verify.click();
			firstlogin = false;
		}
		else
			Thread.sleep(10000);
	}
	
	public static void leadsTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Leads']"));
		tab.click();
		try {
			driver.findElement(By.xpath("//h1[text()='Leads']"));
			System.out.println("PASS: Leads page displayed");
		}catch(NoSuchElementException e) {
			System.out.println("FAIL: Leads page not displayed");
		}
	}
	
	public static void selectView() {
		String inputval = "Today's Leads";
		WebElement leadsdropdown = driver.findElement(By.name("fcf"));
		Select option = new Select(leadsdropdown);
		option.selectByVisibleText(inputval);
	}
	
	public static void logout() throws InterruptedException {	
		WebElement usermenu = driver.findElement(By.id("userNavButton"));
		usermenu.click();
		
		WebElement myprofile = driver.findElement(By.xpath("//a[text()='Logout']"));
		myprofile.click();
		Thread.sleep(5000);
		
		if(driver.getTitle().contains("Login | Salesforce"))
			System.out.println("PASS: Login Salesforce page open");
		else
			System.out.println("FAIL: Login Salesforce page not open");
	}
	
	public static void CheckDefaultView() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Leads']"));
		tab.click();
		
		String expectedview = "Today's Leads";
		
		WebElement go = driver.findElement(By.name("go"));
		go.click();
		
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
		String outputstr = viewdropdown.getFirstSelectedOption().getText();
		if(outputstr.equals(expectedview))
			System.out.println("PASS: " + expectedview + " view page displayed");
		else
			System.out.println("FAIL: " + expectedview + " view page not displayed");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		leadsTab();
		selectView();
		logout();
		login();
		CheckDefaultView();
	}

}
