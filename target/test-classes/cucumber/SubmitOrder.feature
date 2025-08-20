
@tag
Feature: Submit the Order from E-Commerce website
  I want to use this template for my feature file

	Background:
	Given I landed on E-Commerce Page

  @tag2
  Scenario Outline: Positive test of submitting the order
    Given Logged in with username <name> and password <password>
    When I add product <productName> to Cart
    And Checkout <productName> and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on the Confirmation Page
    Examples: 
      | name                | password     | productName     |
      | vtestuser@gmail.com | Testuser@123 | ZARA COAT 3     |
      | vvjtest@gmail.com   | Testuser@123 | ADIDAS ORIGINAL |
