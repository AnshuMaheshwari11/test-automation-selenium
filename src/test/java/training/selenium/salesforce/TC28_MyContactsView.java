package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC28_MyContactsView {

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
	
	public static void MyContactsView() {
		
		String inputstr = "My Contacts";
		WebElement viewlist = driver.findElement(By.id("fcf"));
		Select options = new Select(viewlist);
		if(options.getFirstSelectedOption().getText().equals(inputstr))
			driver.findElement(By.name("go")).click();
		else
			options.selectByVisibleText(inputstr);
			
		//Verify My contacts View 
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
		String outputstr = viewdropdown.getFirstSelectedOption().getText();
		if(outputstr.equals(inputstr))
			System.out.println("PASS: " + inputstr + " view displayed");
		else
			System.out.println("FAIL: " + inputstr + " view not displayed");
		
		WebElement viewtable = driver.findElement(By.id("ext-gen12"));
		List<WebElement> contactslist = viewtable.findElements(By.className("x-grid3-row-table"));
		
		if(!contactslist.isEmpty())
			System.out.println("PASS: " + inputstr + " view details displayed");
		else
			System.out.println("PASS: " + inputstr + " view details not displayed" );
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		contactsTab();
		MyContactsView();
	}

}
