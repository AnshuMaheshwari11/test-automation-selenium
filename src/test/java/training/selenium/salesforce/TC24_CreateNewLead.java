package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC24_CreateNewLead {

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
	
	public static void newLead() {
		WebElement newbtn = driver.findElement(By.xpath("//input[@name='new']"));
		newbtn.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains("New Contact"))
			System.out.println("PASS: New Lead creation page is displayed");
		else
			System.out.println("FAIL: New Lead creation page not displayed");
	}
	
	public static void createlead() {
		String input1 = "ABCD";
		WebElement lastname = driver.findElement(By.id("name_lastlea2"));
		lastname.sendKeys(input1);
		String input2 = "ABCD";
		WebElement companyname = driver.findElement(By.id("lea3"));
		companyname.sendKeys(input2);
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
			
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains(input1))
			System.out.println("PASS: Created New Contact page displayed");
		else
			System.out.println("FAIL: Created New Contact page not displayed");
		
		WebElement verifyname = driver.findElement(By.id("lea2_ileinner"));
		if(verifyname.getText().contains(input1))
			System.out.println("PASS: New Lead name detail displayed");
		else
			System.out.println("FAIL: New Lead name detail not displayed");
		
		WebElement verifycompany = driver.findElement(By.id("lea3_ileinner"));
		if(verifycompany.getText().contains(input2))
			System.out.println("PASS: New company name detail displayed");
		else
			System.out.println("FAIL: New company name detail not displayed");
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		leadsTab();
		newLead();
		createlead();
	}

}
