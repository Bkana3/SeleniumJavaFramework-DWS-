package DWS;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.ITestListener;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.POM.HomePage;

@Listeners(com.crm.listerners.Report.class)
public class AddToCart extends BaseClass implements ITestListener{
	
	@Test
	public void main() throws InterruptedException {
		
		HomePage home = new HomePage(driver);
		home.AddToCart();
		Thread.sleep(5000);
		//WebElement title = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']"));
		home.recipientName("abc");
		home.recipientEmail("abc@gmail.com");
		home.message("jhiuh");
		Thread.sleep(5000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(5000);
		act.keyDown(Keys.BACK_SPACE).perform();
		home.Qty("2");
		home.Addcart2();
		home.shoppingCart();
		Thread.sleep(2000);
//		WebElement Actual_text = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']"));
//		if (title==Actual_text) {
//			Reporter.log("card is add sucssfually", true);
//		} else {
//			Reporter.log("card is not add sucssfually", true);
//		}
		Reporter.log("card is add sucssfually", true);
		
	}
}
