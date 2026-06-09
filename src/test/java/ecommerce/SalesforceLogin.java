package ecommerce;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SalesforceLogin {

	@Test(groups = {"Regression"})
	public void verifyLogin() {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
  
		driver.manage().window().maximize();
		driver.get("https://a3logics3-dev-ed.develop.my.salesforce-setup.com/lightning/setup/SetupOneHome/home");
		// wait.until(ExpectedConditions.elementToBeClickable(By.id("userEmail")));

		driver.findElement(By.id("username")).sendKeys("2006.bhardwaj281@agentforce.com");
		driver.findElement(By.id("password")).sendKeys("salesforceCPQ28Oct");
		driver.findElement(By.id("Login")).click();

		//verfication code
		// temp code = 393SRM1DJV
		WebElement verificationCode = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("tc")));
		verificationCode.sendKeys("4XS8MXW0HH");
		// Click Verify button
		driver.findElement(By.id("save")).click();
		
		driver.quit();
//		

	}

}
