package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC29_ViewContact {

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
	
	public static void ViewContact() {
			
		WebElement hotListElement = driver.findElement(By.className("hotListElement"));
		List<WebElement> recentcontacts = hotListElement.findElements(By.tagName("a"));
		String inputcontact = "Teddy";
		for(WebElement contact : recentcontacts){
				if(contact.getText().equals(inputcontact)) {
					contact.click();
					break;
				}
		}
		
		WebElement actualvalue = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(actualvalue.getText().contains(inputcontact))
			System.out.println("PASS: " + inputcontact + " Contact page displayed");
		else
			System.out.println("FAIL: " + inputcontact + " Contact page not displayed");
		
		WebElement verifyname = driver.findElement(By.id("con2_ileinner"));
		if(verifyname.getText().contains(inputcontact))
			System.out.println("PASS: Contact name detail displayed");
		else
			System.out.println("FAIL: Contact name detail not displayed");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		contactsTab();
		ViewContact();
	}

}
