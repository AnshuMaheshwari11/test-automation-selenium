package training.selenium.salesforce;

import java.util.List;
import org.apache.commons.io.FilenameUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC06_MyProfiles {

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
	
	public static void myProfile() {
		WebElement myprofile = driver.findElement(By.xpath("//a[text()='My Profile']"));
		myprofile.click();
		
		try {
			driver.findElement(By.id("chatterTab"));
			System.out.println("PASS: User profile page displayed");	
		}catch(NoSuchElementException e) {
			System.out.println("FAIL: User profile page not displayed");
		}
	}
	
	public static void editProfile() {
		WebElement editProfile = driver.findElement(By.xpath("//a[@class='contactInfoLaunch editLink']"));
		editProfile.click();
		
		WebElement aboutcontactframe = driver.findElement(By.id("contactInfoContentId"));
		driver.switchTo().frame(aboutcontactframe);
	
		WebElement about = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
		if(about.getAttribute("role").equals("tab")) 
			System.out.println("PASS: About tab displayed");
		else
			System.out.println("FAIL: About tab not displayed");
			
		WebElement contact = driver.findElement(By.xpath("//a[contains(text(),'Contact')]"));
		if(contact.getAttribute("role").equals("tab")) 
			System.out.println("PASS: Contact tab displayed");
		else
			System.out.println("FAIL: Contact tab not displayed");
	}
	
	public static void editAboutTab() {
		WebElement about = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
		about.click();
		
		String firstname = driver.findElement(By.id("firstName")).getAttribute("value");
		String newlastname = "Indian";
			
		WebElement lastname = driver.findElement(By.id("lastName"));
		lastname.clear();
		lastname.sendKeys(newlastname);
			
		WebElement saveall = driver.findElement(By.xpath("//input[@value='Save All']"));
		saveall.click();
	
		driver.switchTo().defaultContent();
			
		String expectedoutput = firstname + " " + newlastname + " ";
		String actualoutput = driver.findElement(By.id("tailBreadcrumbNode")).getText();		
		if(actualoutput.equals(expectedoutput))
			System.out.println("PASS: " + expectedoutput + " is displayed on user profile page");
		else 
			System.out.println("FAIL:" + expectedoutput + " not displayed on user profile page");
	}
	
	public static void post() throws InterruptedException {
		WebElement post = driver.findElement(By.id("publisherAttachTextPost"));
		post.click();
		
		WebElement postframe = driver.findElement(By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']"));
		driver.switchTo().frame(postframe);
		
		WebElement textbox = driver.findElement(By.xpath("//body[contains(text(),'Share an update')]"));
		textbox.clear();
		String  expectedoutput = "Selenium Testing";
		textbox.sendKeys(expectedoutput);
		
		driver.switchTo().defaultContent();
		
		WebElement share = driver.findElement(By.id("publishersharebutton"));
		share.click();
		
		Thread.sleep(3000);
		
		boolean posted = false;
		List<WebElement> feed = driver.findElements(By.xpath("//span[@class='feeditemtext cxfeeditemtext']"));
		for(WebElement feeditem : feed) {
			if(feeditem.findElement(By.tagName("p")).getText().contains(expectedoutput)) {
				posted = true;
				break;
			}
		}
		if(posted)
			System.out.println("PASS: " + expectedoutput + " is posted on profile page");
		else
			System.out.println("FAIL: " + expectedoutput + " not posted on profile page");
	}
	
	public static void uploadfile() throws InterruptedException {
		WebElement file = driver.findElement(By.id("publisherAttachContentPost"));
		file.click();
		
		WebElement uploadfile = driver.findElement(By.id("chatterUploadFileAction"));
		uploadfile.click();
		
		String filepath = "/Users/anshu/Desktop/AutomationTesting/testfiles/TestUploadFile.txt";
		WebElement choosefile = driver.findElement(By.id("chatterFile"));
		choosefile.sendKeys(filepath);
		
		WebElement share = driver.findElement(By.id("publishersharebutton"));
		share.click();
		
		Thread.sleep(3000);
		
		String basename = FilenameUtils.getBaseName(filepath);
		boolean posted = false;
		List<WebElement> feed = driver.findElements(By.className("contentTitleLink"));
		for(WebElement feeditem : feed) {
			if(feeditem.getText().contains(basename)){
				posted = true;
				break;
			}
		}
		if(posted)
			System.out.println("PASS: " + basename + " is posted on profile page");
		else
			System.out.println("FAIL: " + basename + " not posted on profile page");
	}
	
	public static void addPhoto() throws InterruptedException {
	
	WebElement profilephoto = driver.findElement(By.className("chatter-photo"));
	Actions hover = new Actions(driver);
	hover.moveToElement(profilephoto).build().perform();
	
	WebElement addphoto = driver.findElement(By.xpath("//a[text()='Add Photo']"));
	//WebElement addphoto = driver.findElement(By.id("uploadLink"));
	addphoto.click();
	
	WebElement photocontentframe = driver.findElement(By.id("uploadPhotoContentId"));
	driver.switchTo().frame(photocontentframe);
	
	WebElement uploadphoto = driver.findElement(By.className("fileInput"));
	String filepath = "/Users/anshu/Desktop/AutomationTesting/images/hibiscus.jpeg";
	uploadphoto.sendKeys(filepath);
	
	WebElement save = driver.findElement(By.id("j_id0:uploadFileForm:uploadBtn"));
	save.click();
	
	Thread.sleep(3000);
	
	WebElement photocroparea = driver.findElement(By.className("imgCrop_selArea"));
	Actions crop = new Actions(driver);
	crop.clickAndHold(photocroparea).moveByOffset(0,90).release().build().perform();
	
	save = driver.findElement(By.id("j_id0:j_id7:save"));
	save.click();
	
	driver.switchTo().defaultContent();
	Thread.sleep(3000);
	WebElement photostatus = driver.findElement(By.id("uploadLink"));
	if(photostatus.getText().equals("Update"))
		System.out.println("PASS: Photo uploaded");
	else
		System.out.println("FAIL: Photo not uploaded");
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		launch();
		login();
		usermenu();
		myProfile();
		
		editProfile();
		editAboutTab();
		
		post();
		Thread.sleep(1000);
		
		uploadfile();
		Thread.sleep(1000);
		
		addPhoto();
	}
	
}
