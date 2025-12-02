package training.selenium.salesforce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC11_AccountsCreateNewView {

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
		WebElement tab = driver.findElement(By.xpath("//a[text()='Accounts']"));
		tab.click();
	}
	
	public static void createNewView(String name, String uniquename) {
		WebElement createnewview = driver.findElement(By.xpath("//a[text()='Create New View']"));
		createnewview.click();
		
		WebElement viewname = driver.findElement(By.id("fname"));
		viewname.sendKeys(name);
		
		WebElement viewuniqname = driver.findElement(By.id("devname"));
		viewuniqname.click();
		viewuniqname.clear();
		viewuniqname.sendKeys(uniquename);
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
		String outputstr = viewdropdown.getFirstSelectedOption().getText();
		if(outputstr.equals(viewname.getText()))
			System.out.println("PASS: Newly added View" + " displayed in the view list");
		else
			System.out.println("FAIL: Newly added View" + " not displayed in the view list");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		accountsTab();
		String name = "Harry Potter view";
		String uniquename = "HPVu";
		createNewView(name, uniquename);
	}
}
