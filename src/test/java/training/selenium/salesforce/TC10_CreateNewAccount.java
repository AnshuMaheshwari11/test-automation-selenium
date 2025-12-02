package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC10_CreateNewAccount {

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
	
	public static void accountsTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Accounts']"));
		tab.click();
		
		try {
			driver.findElement(By.xpath("//h1[text()='Accounts']"));
			System.out.println("PASS: Accounts page displayed");
		}catch(NoSuchElementException e) {
			System.out.println("FAIL: Accounts page not displayed");
		}
	}
	
	public static void NewAccount() {
		WebElement newbtn = driver.findElement(By.xpath("//input[@name='new']"));
		newbtn.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains("New Account"))
			System.out.println("PASS: New Account edit page is displayed");
		else
			System.out.println("FAIL: New Account edit page not displayed");
	}
	
	public static void createAccount(String newname) {
		WebElement accname = driver.findElement(By.id("acc2"));
		accname.sendKeys(newname);
			
		WebElement acctype = driver.findElement(By.id("acc6"));
		Select typedropdown = new Select(acctype);
		typedropdown.selectByValue("Technology Partner");
			
		WebElement accpriority = driver.findElement(By.name("00Ng5000000HQe2"));
		Select prdropdown = new Select(accpriority);
		prdropdown.selectByValue("High");
			
		WebElement save = driver.findElement(By.name("save"));
		save.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains(newname))
			System.out.println("PASS: Created New Account page displayed");
		else
			System.out.println("FAIL: Created New Account page not displayed");
		
		WebElement verifyaccname = driver.findElement(By.id("acc2_ileinner"));
		if(verifyaccname.getText().contains(newname))
			System.out.println("PASS: New Account name detail displayed");
		else
			System.out.println("FAIL: New Account name detail not displayed");
		
		WebElement verifyacctype = driver.findElement(By.id("acc6_ileinner"));
		if(verifyacctype.getText().equals("Technology Partner"))
			System.out.println("PASS: New Account type detail displayed");
		else
			System.out.println("FAIL: New Account type detail not displayed");
		
		WebElement verifyaccpr = driver.findElement(By.id("00Ng5000000HQe2_ileinner"));
		if(verifyaccpr.getText().equals("High"))
			System.out.println("PASS: New Account priority detail displayed");
		else
			System.out.println("FAIL: New Account priority detail not displayed");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		accountsTab();
		NewAccount();
		
		String newname = "star wars";
		createAccount(newname);
	}

}
