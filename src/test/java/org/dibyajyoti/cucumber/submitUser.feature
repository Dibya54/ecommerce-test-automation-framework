@tag
Feature: Purchase the order from Ecommerce website

  Background:
    Given I landed on Ecommerce Page
  @tag2
  Scenario Outline: Positive test of submitting the order
    Given Logged in with username <name> and <password>
    When I add product <productName> to the Cart
    And Checkout the <productName> and submit the order
    Then "Thankyou for the order." message is displayed on the confirmationPage
    Examples:
      | name           | password      | productName
      | dj544@gmail.com| Dibyajyoti@123| ADIDAS ORIGINAL
