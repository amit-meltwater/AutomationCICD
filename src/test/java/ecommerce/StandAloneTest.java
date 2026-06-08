package ecommerce;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class StandAloneTest {

	@Test(groups = {"Regression"})
	public void CommerceLogin() {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

		driver.get("https://rahulshettyacademy.com/client");
		wait.until(ExpectedConditions.elementToBeClickable(By.id("userEmail")));

		driver.findElement(By.id("userEmail")).sendKeys("2006.bhardwaj@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("omsh@nti5June");
		driver.findElement(By.id("login")).click();

//		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
//		System.out.println("Total Products: " + products.size());
//
//		products.forEach(item ->
//		    System.out.println(
//		        item.findElement(By.cssSelector("b")).getText()
//		    )
//		);
//		
//		WebElement productName = products.stream().filter(item->
//		item.findElement(By.cssSelector("b")).getText().trim().equalsIgnoreCase("ZARA COAT 3")).findFirst().orElse(null);
//		//productName.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//		if(productName != null) {
//		    productName.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//		} else {
//		    System.out.println("Product not found");
//		}

	}

}
