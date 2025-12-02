package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC36_BlockCalEvent {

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
	
	public static void openCalender() {
		
		WebElement tab = driver.findElement(By.xpath("//li[@id='home_Tab']/a"));
		tab.click();
		
		WebElement currentdate = driver.findElement(By.xpath("//span[@class='pageDescription']/a"));
		currentdate.click();
		
		WebElement calpage = driver.findElement(By.xpath("//h1[@class='pageType']"));
		if(calpage.getText().contains("Calendar"))
			System.out.println("PASS: Calendar page displayed");
		else
			System.out.println("FAIL: Calendar page not displayed");
	}
	
	public static void createCalEvent(String starttime,String endtime, String subject) throws InterruptedException {
		
		int rowindex = -1;
		List<WebElement> hourlist = driver.findElements(By.xpath("//div[contains(@class,'hourRowLabel timeCellDnD evenHour')]/a"));
		for(WebElement hr : hourlist) {
			if(hr.getText().contains(starttime)) {
				rowindex = hourlist.indexOf(hr);
				hr.click();
				break;
			}
		}
		WebElement neweventpage = driver.findElement(By.xpath("//h2[@class='pageDescription']"));
		if(neweventpage.getText().contains("New Event"))
			System.out.println("PASS: New Event Calender page displayed");
		else
			System.out.println("FAIL: New Event Calender page not displayed");
	
		WebElement subjectfield = driver.findElement(By.xpath("//input[@id='evt5']/following-sibling::a[1]"));
		subjectfield.click();
	
		String parentString = driver.getWindowHandle();
		for(String windowhandle : driver.getWindowHandles()) {
			if(!windowhandle.equals(parentString))
				driver.switchTo().window(windowhandle);
		}
		
		List<WebElement> sublist = driver.findElements(By.xpath("//li/a"));
		for(WebElement item : sublist) {
			if(item.getText().contains(subject)){
				item.click();
				break;
			}	
		}
		driver.switchTo().window(parentString);
		
		WebElement selectendtime = driver.findElement(By.id("EndDateTime_time"));
		selectendtime.click();
		
		List<WebElement> timepickerlist = driver.findElements(By.xpath("//div[@id='simpleTimePicker']/div"));
		for(WebElement picktime : timepickerlist) {
			if(picktime.getText().equalsIgnoreCase(endtime)){
				picktime.click();
				break;
			}
		}	
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		String xpath = "//td[@class='dayBlock']/div[" + rowindex +"]";
		WebElement eventblock = driver.findElement(By.xpath(xpath));
		if(eventblock.findElement(By.xpath("//a/span")).getText().equals(subject))
			System.out.println("PASS: Event block created");
		else
			System.out.println("PASS: Event block created");
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		openCalender();
		
		String starttime = "8:00 PM";
		String endtime = "9:00 PM";
		String subject = "Other";
		
		createCalEvent(starttime, endtime, subject);
	}

}
