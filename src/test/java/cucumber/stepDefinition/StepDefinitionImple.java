package cucumber.stepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import automationtest.pageObjects.CartPage;
import automationtest.pageObjects.CheckoutPage;
import automationtest.pageObjects.ConfirmationPage;
import automationtest.pageObjects.ProductCatalogue;
import automationtest.tests.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImple extends BaseTest {
	
	//WebDriver driver;
	ProductCatalogue productCatalogue = new ProductCatalogue(driver);
	CartPage cartpage = new CartPage(driver);
	CheckoutPage checkoutPage = new CheckoutPage(driver);
	
	@Given("I landed on E-Commerce Page")
	public void i_landed_on_ECommerce_Page() throws IOException {
		launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_username_and_password(String username, String password) {
		landingpage.loginApplication(username, password);
		
	}
	
	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_Cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		productCatalogue.goToCartPage();
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) {
		
		Boolean match = cartpage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		cartpage.goToCheckout();
		
		checkoutPage.selectCountry("india");
		checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on the Confirmation Page")
	public void message_is_displayed_on_the_Confirmation_Page(String string) {
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}

}
