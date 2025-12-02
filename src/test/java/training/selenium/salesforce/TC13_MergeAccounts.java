package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC13_MergeAccounts {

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
		WebElement accounts = driver.findElement(By.xpath("//a[text()='Accounts']"));
		accounts.click();
	}
	
	public static void createAccountsToMerge() {
		WebElement newbtn = driver.findElement(By.xpath("//input[@name='new']"));
		newbtn.click();
		
		String newname = "star wars1";
		driver.findElement(By.id("acc2")).sendKeys(newname);
		driver.findElement(By.name("save_new")).click();
			
		newname = "star wars2";
		driver.findElement(By.id("acc2")).sendKeys(newname);
		driver.findElement(By.name("save_new")).click();
		
		newname = "star wars3";
		driver.findElement(By.id("acc2")).sendKeys(newname);
		driver.findElement(By.name("save_new")).click();
		
		newname = "star wars4";
		driver.findElement(By.id("acc2")).sendKeys(newname);
		driver.findElement(By.name("save")).click();
			
	}
	
	public static void mergeAccounts() {
		
		WebElement mergeacc = driver.findElement(By.xpath("//a[text()='Merge Accounts']"));
		mergeacc.click();
		
		WebElement mergepage = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
		if(mergepage.getText().equals("Merge My Accounts"))
			System.out.println("PASS: Merge My Accounts page displayed");
		else
			System.out.println("FAIL: Merge My Accounts page not displayed");
		
		WebElement search = driver.findElement(By.id("srch"));
		search.sendKeys("star");
		
		WebElement findbtn = driver.findElement(By.name("srchbutton"));
		findbtn.click();
		
		List<WebElement> accountslist = driver.findElements(By.xpath("//table[@class='list']/tbody/tr/td[1]"));
		for(WebElement account : accountslist) {
			String name = account.getText();
			if(name.equals("star wars1") || name.equals("star wars2")) {
				account.findElement(By.xpath("preceding-sibling::th/input[@name='cid']")).click();
			}
		}
		WebElement next = driver.findElement(By.name("goNext"));
		next.click();
		
		WebElement merge = driver.findElement(By.name("save"));
		merge.click();
	
		String popuptext = driver.switchTo().alert().getText();
		if(popuptext.contains("Proceed with the record merge?"))
			System.out.println("PASS: New pop up for account merge confirmation is displayed");
		
		driver.switchTo().alert().accept();
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		//accountsTab();
		//createAccountsToMerge();
		accountsTab();
		mergeAccounts();
	}
}
