package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC32_ContactsSaveAndNew {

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
	
	public static void newContact() {
		WebElement newbtn = driver.findElement(By.xpath("//input[@name='new']"));
		newbtn.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains("New Contact"))
			System.out.println("PASS: New Contact edit page is displayed");
		else
			System.out.println("FAIL: New Contact edit page not displayed");
	}
	
	public static void contactSaveAndNew() {
		String input1 = "Indian";
		WebElement lastname = driver.findElement(By.id("name_lastcon2"));
		lastname.sendKeys(input1);
		String input2 = "Global Media";
		WebElement accname = driver.findElement(By.id("con4"));
		accname.sendKeys(input2);
		
		WebElement save_new = driver.findElement(By.name("save_new"));
		save_new.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains(input1))
			System.out.println("PASS: Created New Contact page displayed");
		else
			System.out.println("FAIL: Created New Contact page not displayed");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		contactsTab();
		newContact();
		contactSaveAndNew();
	}

}
