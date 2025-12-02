package training.selenium.salesforce;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC14_CreateAccountReport {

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
	
	public static void lastActivity() {
		
		WebElement mergeacc = driver.findElement(By.xpath("//a[text()='Accounts with last activity > 30 days']"));
		mergeacc.click();
		
		WebElement page = driver.findElement(By.className("pageDescription"));
		if(page.getText().contains("Unsaved Report"))
			System.out.println("PASS: Unsaved Report page is displayed");
		else
			System.out.println("FAIL: Unsaved Report page not displayed");
	}
	
	public static void fillAndSaveReport() throws InterruptedException {
		WebElement datefield = driver.findElement(By.id("ext-gen20"));
		datefield.click();
		
		WebElement createddate = driver.findElement(By.xpath("//div[text()='Created Date']"));
		createddate.click();
	
		WebElement fromicon = driver.findElement(By.id("ext-gen153"));
		fromicon.click();
		WebElement fromtoday = driver.findElement(By.xpath("//table[@id='ext-comp-1114']"));
		fromtoday.findElement(By.tagName("button")).click();
		
		WebElement toicon = driver.findElement(By.id("ext-gen155"));
		toicon.click();
		WebElement tilltoday = driver.findElement(By.xpath("//table[@id='ext-comp-1116']"));
		tilltoday.findElement(By.tagName("button")).click();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
        String fromdatestr = driver.findElement(By.name("endDate")).getAttribute("value");
		String todatestr = driver.findElement(By.name("startDate")).getAttribute("value");
		
        LocalDate fromdate = LocalDate.parse(fromdatestr, formatter);
        LocalDate todate = LocalDate.parse(todatestr, formatter);

		List<WebElement> reportdata = driver.findElements(By.xpath("//div[contains(@class,'x-grid3-col-LAST_UPDATE')]"));
		
		boolean isqualified = true;
		for(WebElement account:reportdata ) {
			String datetocheckstr = account.getText();
			LocalDate datetocheck = LocalDate.parse(datetocheckstr, formatter);
			if (datetocheck.isBefore(fromdate)||datetocheck.isAfter(todate)) {
				isqualified = false;
				break;
			}
		}
		if(isqualified)
			System.out.println("PASS: List of accounts qualified are displayed");
		else
			System.out.println("FAIL: List of accounts qualified not displayed");
			
		WebElement save = driver.findElement(By.xpath("//button[text()='Save']"));
		save.click();
	
		String input1 = "Daily Report7";
		WebElement reportname = driver.findElement(By.name("reportName"));
		reportname.sendKeys(input1);
		
		WebElement reportuniqname = driver.findElement(By.name("reportDevName"));
		reportuniqname.click();
		reportuniqname.sendKeys("_uniq");
		
		Thread.sleep(1000);
		
		String xpath = "//em/button[contains(text(), 'Save and Run Report')]";
		WebElement buttonElement = driver.findElement(By.xpath(xpath));
	    buttonElement.click();
	    
	    Thread.sleep(3000);
	   
	    WebElement popupclose = driver.findElement(By.id("stateCountryPicklistWarningX"));
	    Thread.sleep(1000);
	    popupclose.click();
	    
	    WebElement page = driver.findElement(By.xpath("//h1[@class='noSecondHeader pageType']"));
	    if(page.getText().equals(input1))
	    	System.out.println("PASS: report page with details and report name is displayed.");
	    else
			System.out.println("FAIL: report page with details and report name not displayed.");
	}
		
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		accountsTab();
		lastActivity();
		fillAndSaveReport();
	}
}
