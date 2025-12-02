package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC23_LeadsViewGo {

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
	}
	
	public static void selectView() {
		String inputval = "Today's Leads";
		WebElement leadsdropdown = driver.findElement(By.name("fcf"));
		Select option = new Select(leadsdropdown);
		option.selectByVisibleText(inputval);
	
		WebElement go = driver.findElement(By.name("go"));
		go.click();
		
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
		String outputstr = viewdropdown.getFirstSelectedOption().getText();
		if(outputstr.equals(inputval))
			System.out.println("PASS: " + inputval + " view page displayed");
		else
			System.out.println("FAIL: " + inputval + " view page not displayed");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		leadsTab();
		selectView();
	}

}
