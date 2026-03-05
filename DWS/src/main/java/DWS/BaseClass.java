package DWS;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.POM.HomePage;
import com.crm.POM.LoginPage;



public class BaseClass {
	public static WebDriver driver = null;
	
	
	@BeforeClass
	public static void preCondition() throws IOException {
		String browser=ReadFromProperties.readProperty("browser");
		//System.out.println(browser);
		String url =ReadFromProperties.readProperty("url");
		//System.out.println(url);
		
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver= new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();
		} 
		else if (browser.equalsIgnoreCase("internetExplorer")) {
			driver= new InternetExplorerDriver();
		} 
		else if (browser.equalsIgnoreCase("safari")) {
			driver= new SafariDriver();
		} 
		else {
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	
	@BeforeMethod
	public static void login() throws IOException, InterruptedException {
		String username = ReadFromProperties.readProperty("username");
		String password = ReadFromProperties.readProperty("password");
		
		
		LoginPage log =new LoginPage(driver);
		log.login();
		log.Email(username);
		log.password(password);
		log.rememberMe();
		log.login_butt();
		Thread.sleep(2000);
		
	}
	
	@AfterMethod
	public static void logOut() throws InterruptedException {
		HomePage home= new HomePage(driver);
		Thread.sleep(2000);
		home.logout();
		Thread.sleep(2000);
		
	}
	
	@AfterClass
	public static void postCondition() {
		driver.quit();
		
	}
}
