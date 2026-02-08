package mouseOverMovement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import library.Reusability;
import utility.Helper;

public class MouseMovementConcept {

	public static void main(String[] args) {
		
		WebDriver driver = Helper.startBrowser("Chrome");
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		
		Reusability.capturedScreenshot(driver, "1. Launch Application");
		
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']"))).build().perform();
		
		driver.findElement(By.xpath("//span[normalize-space()='Customer Login']")).click();
		Reusability.capturedScreenshot(driver, "2. Logout EaseMyTrip Application");
		driver.quit();
		
	}
	
	
}
