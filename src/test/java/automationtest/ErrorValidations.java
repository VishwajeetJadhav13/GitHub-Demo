package automationtest;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import automationtest.pageObjects.CartPage;
import automationtest.pageObjects.CheckoutPage;
import automationtest.pageObjects.ConfirmationPage;
import automationtest.pageObjects.LandingPage;
import automationtest.pageObjects.ProductCatalogue;
import automationtest.tests.BaseTest;
import automationtest.tests.Retry;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidations extends BaseTest {

	@Test(groups={"ErrorHandling"}) //retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		String productname = "ZARA COAT 3";
		
		landingpage.loginApplication("testuser@gmail.com", "Testuser@123");
		
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
			

	}

}
