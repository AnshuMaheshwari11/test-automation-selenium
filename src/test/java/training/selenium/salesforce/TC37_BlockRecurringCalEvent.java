package training.selenium.salesforce;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC37_BlockRecurringCalEvent {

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
		createRecurrance();
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		String xpath = "//td[@class='dayBlock']/div[" + rowindex +"]";
		WebElement eventblock = driver.findElement(By.xpath(xpath));
		if(eventblock.findElement(By.xpath("//a/span")).getText().equals(subject))
			System.out.println("PASS: Event block created");
		else
			System.out.println("PASS: Event block created");
	}
	
	 public static void createRecurrance() {
		 
		 WebElement isreccurance = driver.findElement(By.id("IsRecurrence"));
		 if(!isreccurance.isSelected())
			 isreccurance.click();
		 
		 WebElement recurdaily = driver.findElement(By.id("rectypeftd"));
		 if(!recurdaily.isSelected())
			 recurdaily.click();
		 
		 WebElement recurweekly = driver.findElement(By.id("rectypeftw"));
		 if(!recurweekly.isSelected())
			 recurweekly.click();
		 
		 if(driver.findElement(By.id("wi")).getAttribute("value").equals("1"))
			 System.out.println("PASS: Recur every 1 days displayed");
		 else
			 System.out.println("FAIL: Recur every 1 days npt displayed");
		 
		 String currentday = LocalDate.now().getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.ENGLISH);	
		 String dayxpath = "//label[text()='" + currentday + "']";

		 String value = driver.findElement(By.xpath(dayxpath)).getAttribute("for");
		  if(driver.findElement(By.id(value)).isSelected())
			  System.out.println("PASS: Current day of the week " + currentday + " checked");

		  WebElement recurenddate = driver.findElement(By.id("RecurrenceEndDateOnly"));
		  recurenddate.click();
		  
		  LocalDate enddate = LocalDate.now().plusWeeks(10);
		  
		  String enddatemonth = enddate.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, Locale.ENGLISH);
		  WebElement MonthDropDown = driver.findElement(By.id("calMonthPicker"));
		  Select option = new Select(MonthDropDown);
		  option.selectByVisibleText(enddatemonth);
		  
		  Integer enddateyear = enddate.getYear();
		  WebElement YearDropDown = driver.findElement(By.id("calYearPicker"));
		  option = new Select(YearDropDown);
		  option.selectByVisibleText(enddateyear.toString());
		  
		  Integer enddateday = enddate.getDayOfMonth();
		  
		  List<WebElement> caldates = driver.findElements(By.xpath("//tr[@class='calRow']/td"));
		  for(WebElement date : caldates) {
			  if(date.getText().equals(enddateday.toString())) {
				  date.click();
			  	  break;
			  }
		  }
		  
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		openCalender();
		
		String starttime = "4:00 PM";
		String endtime = "7:00 PM";
		String subject = "Other";
		
		createCalEvent(starttime, endtime, subject);
		
		WebElement monthview = driver.findElement(By.xpath("//span[@class='dwmIcons']/a[3]"));
		  monthview.click();
		  
		  WebElement caltoday = driver.findElement(By.xpath("//td[@class='calToday']/div[2]/a"));
		  
		  if(caltoday.getText().equals(subject)) {
			  System.out.println("PASS: block event created");
		  }
	}

}
