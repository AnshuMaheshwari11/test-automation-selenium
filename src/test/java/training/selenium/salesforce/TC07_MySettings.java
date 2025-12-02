package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC07_MySettings {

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
	
	public static void usermenu() {
		WebElement usermenu = driver.findElement(By.id("userNavButton"));
		usermenu.click();
	}
	
	public static void mySettings() {
		WebElement mysettings = driver.findElement(By.xpath("//a[text()='My Settings']"));
		mysettings.click();
		
		WebElement personalsetup = driver.findElement(By.xpath("//a[@id='PersonalSetup_font']/span[1]"));
		System.out.println(personalsetup.getText());
		if(personalsetup.getText().equals("My Settings"))
			System.out.println("PASS: My Settings page displayed");	
		else
			System.out.println("FAIL: My Settings page not displayed");
	}
		
	public static void personal() {
		WebElement personal = driver.findElement(By.id("PersonalInfo_font"));
		personal.click();
		
		WebElement loginhistory = driver.findElement(By.id("LoginHistory_font"));
		loginhistory.click();
		
		WebElement loginhistorypage = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
		if(loginhistorypage.getText().equals("Login History"))
			System.out.println("PASS: My Settings page displayed");	
		else
			System.out.println("FAIL: My Settings page not displayed");
		
		WebElement downloadhistory = driver.findElement(By.xpath("//a[contains(text(),'Download login history')]"));
		downloadhistory.click();
	}
	
	public static void displayLayout() {
		WebElement displaylayout = driver.findElement(By.id("DisplayAndLayout_font"));
		displaylayout.click();
		
		WebElement customizetabs = driver.findElement(By.id("CustomizeTabs_font"));
		customizetabs.click();
		
	}
	public static void customize() {
		
		WebElement customapp = driver.findElement(By.id("p4"));
		Select options = new Select(customapp);
		options.selectByVisibleText("Salesforce Chatter");
		
		WebElement availabletabs = driver.findElement(By.id("duel_select_0"));
		Select availableoptions = new Select(availabletabs);
		for(WebElement option : availableoptions.getOptions()) {
			if(option.getText().equals("Reports")) {
				availableoptions.selectByVisibleText("Reports");
				break;
			}
		}
		WebElement add = driver.findElement(By.id("duel_select_0_right"));
		add.click();
		
		boolean found = false;
		WebElement selectedtabs = driver.findElement(By.id("duel_select_1"));
		Select selectedoptions = new Select(selectedtabs);
		for(WebElement option : selectedoptions.getOptions()) {
			if(option.getText().equals("Reports")) {
				found = true;
				break;
			}
		}
		if(found)
			System.out.println("PASS: Reports field is added to Selected Tabs list ");
		else
			System.out.println("FAIL: Reports field not added to Selected Tabs list ");
			
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		WebElement menu = driver.findElement(By.id("tsidButton"));
		menu.click();
		WebElement salesforcechatter = driver.findElement(By.xpath("//a[text()='Salesforce Chatter']"));
		salesforcechatter.click();
		
		found = false;
		List<WebElement> tablist = driver.findElement(By.id("tabBar")).findElements(By.tagName("li"));
		for(WebElement tab:tablist) {
			if(tab.findElement(By.tagName("a")).getText().equals("Reports")) {
				found=true;
				break;
			}	
		}
		if(found)
			System.out.println("PASS: Reports tab added on top of Salesforce chatter page");
		else
			System.out.println("FAIL: Reports tab not added on top of Salesforce chatter page");
		
		menu = driver.findElement(By.id("tsidButton"));
		menu.click();
		WebElement sales = driver.findElement(By.xpath("//a[text()='Sales']"));
		sales.click();
		
		found = false;
		tablist = driver.findElement(By.id("tabBar")).findElements(By.tagName("li"));
		for(WebElement tab:tablist) {
			if(tab.findElement(By.tagName("a")).getText().equals("Reports")) {
				found =true;
				break;
			}
		}	
		if(found)	
			System.out.println("PASS: Reports tab added on top of Sales page");
		else
			System.out.println("FAIL: Reports tab not added on top of Sales page");

		menu = driver.findElement(By.id("tsidButton"));
		menu.click();
		WebElement marketing = driver.findElement(By.xpath("//a[text()='Marketing CRM Classic']"));
		marketing.click();
		
		found = false;
		tablist = driver.findElement(By.id("tabBar")).findElements(By.tagName("li"));
		for(WebElement tab:tablist) {
			if(tab.findElement(By.tagName("a")).getText().equals("Reports")) {
				found =true;
				break;
			}
		}	
		if(found)	
			System.out.println("PASS: Reports tab added on top of Marketing page");
		else
			System.out.println("FAIL: Reports tab not added on top of Marketing page");
	}
	
	public static void email() {
		WebElement email = driver.findElement(By.id("EmailSetup_font"));
		email.click();
		
		WebElement emailsettings = driver.findElement(By.id("EmailSettings_font"));
		emailsettings.click();
	}
	
	public static void myEmailSettings() {
		WebElement emailname = driver.findElement(By.id("sender_name"));
		emailname.clear();
		emailname.sendKeys("Anshu M");;
		
		WebElement emailaddr = driver.findElement(By.id("sender_email"));
		emailaddr.clear();
		emailaddr.sendKeys("anshumalani@gmail.com");;
		
		WebElement bcc = driver.findElement(By.id("auto_bcc1"));
		bcc.click();
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		WebElement loginhistorypage = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
		if(loginhistorypage.getText().equals("My Email Settings"))
			System.out.println("PASS: My Settings page displayed");	
		else
			System.out.println("FAIL: My Settings page not displayed");
		
		String expectedmsg = "Your settings have been successfully saved.";
		WebElement msg = driver.findElement(By.className("messageText"));
		if(msg.getText().equals(expectedmsg))
			System.out.println("Pass: \"" + expectedmsg + "\" displayed");
	}
	
	public static void calenderAndReminders() {
		WebElement calrem = driver.findElement(By.id("CalendarAndReminders_font"));
		calrem.click();
		
		WebElement activityrem = driver.findElement(By.id("Reminders_font"));
		activityrem.click();
		
		WebElement testreminder = driver.findElement(By.id("Reminders_font"));
		testreminder.click();
		

		for(String window: driver.getWindowHandles()) {
			driver.switchTo().window(window);
		}
		
		if(driver.getTitle().contains("Reminders"))
			System.out.println("PASS: Reminder popup window displayed");
		else
			System.out.println("FAIL: Reminder popup window not displayed");
		
	}

	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		
		usermenu();
		mySettings();
		personal();
		
		displayLayout();
		customize();
		
		usermenu();
		mySettings();
		email();
		myEmailSettings();
		
		calenderAndReminders();	
	}
	
}
