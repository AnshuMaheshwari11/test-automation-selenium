package training.selenium.salesforce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC12_AccountsEditView {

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
	
	public static void editView(String viewname) {
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
		viewdropdown.selectByVisibleText(viewname);
		
		WebElement edit = driver.findElement(By.xpath("//a[text()='Edit']"));
		edit.click();
		
		WebElement editviewpage = driver.findElement(By.className("pageDescription"));
		if(editviewpage.getText().contains("Edit View"))
			System.out.println("PASS: " + viewname + " edit page is displayed");
		else
			System.out.println("FAIL: " + viewname + " edit page not displayed");
	}
	
	public static void updateDetails(String newval, String filterfield, String filterval) {
		WebElement viewname = driver.findElement(By.id("fname"));
		viewname.clear();
		viewname.sendKeys(newval);
		
		Select fieldoption = new Select(driver.findElement(By.id("fcol1")));
		fieldoption.selectByVisibleText(filterfield);
		
		String filterop = "contains";
		Select operatoroption = new Select(driver.findElement(By.id("fop1")));
		operatoroption.selectByVisibleText(filterop);
		
		WebElement value = driver.findElement(By.id("fval1"));
		value.sendKeys(filterval);
		
		Select availablefields = new Select(driver.findElement(By.id("colselector_select_0")));
		availablefields.selectByVisibleText("Last Activity");
		WebElement add = driver.findElement(By.id("colselector_select_0_right"));
		add.click();
		
		WebElement save = driver.findElement(By.name("save"));
		save.click();
		
		Select viewdropdown = new Select(driver.findElement(By.name("fcf")));
		String updatedval = viewdropdown.getFirstSelectedOption().getText();
		if(updatedval.equals(newval))
			System.out.println("PASS: Newely added View " + newval + " displayed");
		else
			System.out.println("FAIL: Newely added View " + newval + " not displayed");
		
		boolean found = false;
		List<WebElement> cols = driver.findElements(By.xpath("//tr[@class='x-grid3-hd-row']/td/div"));
		for(WebElement name: cols) {
			if(name.getText().equals("Last Activity")) {
				found=true;
				break;
			}
		}
		if(found)
			System.out.println("PASS: Last activity column added");
		else
			System.out.println("FAIL: Last activity column not added");

		//Verify view contains all accounts
		boolean isfiltered = true;
		List<WebElement> acclist = driver.findElements(By.xpath("//div[@id='ext-gen12']/div/table/tbody/tr/td[4]"));
		for(WebElement accname : acclist) {
			String actualoutput = accname.findElement(By.tagName("span")).getText();
			if(!actualoutput.toLowerCase().contains(filterval.toLowerCase())) {
				isfiltered = false;
				break;
			}
		}
		if(isfiltered)
			System.out.println("PASS: All account names are displayed which contains \"" + filterval + "\"");
		else
			System.out.println("FAIL: All account names are not displayed which contains \"" + filterval + "\"");
	}
	
	public static void main(String[] args) throws InterruptedException {
		launch();
		login();
		accountsTab();
		
		String viewname = "Harry Potter view";
		editView(viewname);
		
		String newval = "Harry Potter view 1";
		String filterfield = "Account Name";
		String filterval = "a";
		updateDetails(newval,filterfield,filterval);
	}
}
