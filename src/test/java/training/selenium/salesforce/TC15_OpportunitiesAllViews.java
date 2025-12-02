package training.selenium.salesforce;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC15_OpportunitiesAllViews {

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

	public static void opportunitiesTab() {
		WebElement tab = driver.findElement(By.xpath("//a[text()='Opportunities']"));
		tab.click();
		
		WebElement page = driver.findElement(By.className("pageType"));
		if(page.getText().equals("Opportunities"))
			System.out.println("PASS: Opportunities page displayed");
		else
			System.out.println("FAIL: Opportunities page not displayed");
	}
	
	public static void oppurtunitiesViews() {
		String[] expectedoutput = { "All Opportunities", "Closing Next Month", 
									"Closing This Month", "My Opportunities", 
									"New This Week","New Last Week","Opportunity Pipeline",
									"Recently Viewed Opportunities","Private","Won"};
		
		WebElement Optydropdown = driver.findElement(By.name("fcf"));
		List<WebElement> options = Optydropdown.findElements(By.tagName("option"));
		List<String> optionlist = new ArrayList<>();
		for(WebElement option : options)
			optionlist.add(option.getText());
			
		for(int i=0; i<expectedoutput.length; i++) {
			if(optionlist.contains(expectedoutput[i]))
				System.out.println("PASS: " + expectedoutput[i] + " is available");
			else 
				System.out.println("FAIL: " + expectedoutput[i] + " not available");
		}
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		opportunitiesTab();
		oppurtunitiesViews();
	}

}
