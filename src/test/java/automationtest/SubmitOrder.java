package automationtest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationtest.pageObjects.CartPage;
import automationtest.pageObjects.CheckoutPage;
import automationtest.pageObjects.ConfirmationPage;
import automationtest.pageObjects.LandingPage;
import automationtest.pageObjects.OrderPage;
import automationtest.pageObjects.ProductCatalogue;
import automationtest.tests.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrder extends BaseTest {

	String productname = "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void standAloneTest(HashMap<String, String> input) throws InterruptedException, IOException {
		
		landingpage.loginApplication(input.get("email"), input.get("password"));
		
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		productCatalogue.goToCartPage();
		
		CartPage cartpage = new CartPage(driver);
		Boolean match = cartpage.VerifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		cartpage.goToCheckout();
		
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.selectCountry("india");
		checkoutPage.submitOrder();
		
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
			

	}
	
	@Test(dependsOnMethods = {"standAloneTest"})
	public void OrderHistoryTest() {
		landingpage.loginApplication("vtestuser@gmail.com", "Testuser@123");
		OrderPage orderpage = new OrderPage(driver);
		orderpage.goToOrderPage();
		Assert.assertTrue(orderpage.VerifyOrderDisplay(productname));
		
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "vtestuser@gmail.com");
//		map.put("password", "Testuser@123");
//		map.put("productName", "ZARA COAT 3");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "vvjtest@gmail.com");
//		map1.put("password", "Testuser@123");
//		map1.put("productName", "ADIDAS ORIGINAL");
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\automationtest\\data\\PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)}, {data.get(1)}};
	}

}
