package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC35_CustomizeTabRemoval {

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
	
	public static void plusicon()
	{
		WebElement tab = driver.findElement(By.xpath("//li[@id='AllTab_Tab']/a"));
		tab.click();
		WebElement page = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
	    if(page.getText().equals("All Tabs"))
	    	System.out.println("PASS: All Tabs page is displayed.");
	    else
			System.out.println("FAIL: All Tabs not not displayed.");
	}
	
	public static void customizeMyTabs(String tabtoremove)
	{
		WebElement tab = driver.findElement(By.name("customize"));
		tab.click();
		
		WebElement customapp = driver.findElement(By.id("p4"));
		Select options = new Select(customapp);
		options.selectByVisibleText("Content");
		
		WebElement selectedtabs = driver.findElement(By.id("duel_select_1"));
		Select selectedoptions = new Select(selectedtabs);
		for(WebElement option : selectedoptions.getOptions()) {
			if(option.getText().equals(tabtoremove)) {
				selectedoptions.selectByVisibleText(tabtoremove);
				break;
			}
		}
		WebElement remove = driver.findElement(By.id("duel_select_0_left"));
		remove.click();
		
		boolean found = false;
		WebElement availabletabs = driver.findElement(By.id("duel_select_0"));
		Select availableoptions = new Select(availabletabs);
		for(WebElement option : availableoptions.getOptions()) {
			if(option.getText().equals(tabtoremove)) {
				found = true;
				break;
			}
		}
		if(found)
			System.out.println("PASS: \"" + tabtoremove + "\" tab removed from Selected Tabs");
		else
			System.out.println("FAIL: \"" + tabtoremove + "\" tab not removed from Selected Tabs");
			
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		WebElement page = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
	    if(page.getText().equals("All Tabs"))
	    	System.out.println("PASS: All Tabs page is displayed.");
	    else
			System.out.println("FAIL: All Tabs not not displayed.");
	    
	}
	
	public static void verifyRemovedTab(String removedtab) {
		boolean found = false;
		List<WebElement> tablist = driver.findElement(By.id("tabBar")).findElements(By.tagName("li"));
		for(WebElement tab:tablist) {
			if(tab.findElement(By.tagName("a")).getText().equals("removedtab")) {
				found=true;
				break;
			}	
		}
		if(!found)
			System.out.println("PASS: \"" + removedtab + "\" tab removed from tab bar");
		else
			System.out.println("FAIL: \"" + removedtab + "\" tab removed from tab bar");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		plusicon();
		String tabtoremove = "Libraries";
		customizeMyTabs(tabtoremove);
		logout();
		login();
		verifyRemovedTab(tabtoremove);
	}

}
