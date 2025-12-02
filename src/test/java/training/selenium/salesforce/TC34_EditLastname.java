package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC34_EditLastname {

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
	
	public static void homeTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Home']"));
		tab.click();
		
		WebElement username = driver.findElement(By.xpath("//h1[@class='currentStatusUserName']/a"));
		username.click();
	}

	public static void editProfile() {
		WebElement editProfile = driver.findElement(By.xpath("//a[@class='contactInfoLaunch editLink']"));
		editProfile.click();
		
		WebElement aboutcontactframe = driver.findElement(By.id("contactInfoContentId"));
		driver.switchTo().frame(aboutcontactframe);
			
		WebElement contact = driver.findElement(By.xpath("//a[contains(text(),'Contact')]"));
		if(contact.getAttribute("class").equals("zen-current")) 
			System.out.println("PASS: Contact tab displayed");
		else
			System.out.println("FAIL: Contact tab not displayed");
	}
	
	public static void editAboutTab() {
		WebElement about = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
		about.click();
		
		String firstname = driver.findElement(By.id("firstName")).getAttribute("value");
		String newlastname = "ABCD";
			
		WebElement lastname = driver.findElement(By.id("lastName"));
		lastname.clear();
		lastname.sendKeys(newlastname);
			
		WebElement saveall = driver.findElement(By.xpath("//input[@value='Save All']"));
		saveall.click();
	
		driver.switchTo().defaultContent();
			
		String expectedoutput = firstname + " " + newlastname + " ";
		String actualoutput = driver.findElement(By.id("tailBreadcrumbNode")).getText();		
		if(actualoutput.equals(expectedoutput))
			System.out.println("PASS: " + expectedoutput + " is displayed on user profile page");
		else 
			System.out.println("FAIL:" + expectedoutput + " not displayed on user profile page");
		
		WebElement usermenulabel = driver.findElement(By.id("userNavLabel"));		
		
		if(usermenulabel.getText().equals(firstname + " " + newlastname))
			System.out.println("PASS: " + expectedoutput + " is displayed on user menu");
		else 
			System.out.println("FAIL:" + expectedoutput + " not displayed on user menu");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		homeTab();
		editProfile();
		editAboutTab();
	}

}
