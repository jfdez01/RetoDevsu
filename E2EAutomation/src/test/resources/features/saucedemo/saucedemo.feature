@PurchaseFlowSauceDemo
Feature: Purchase flow on SauceDemo
  Background:
    Given Jorge want to login to web page ST as Customer

  @PurchaseSauceDemo
  Scenario: Successful purchase of two products on SauceDemo
    When I add two products to the cart
    And I view the shopping cart
    And I complete the purchase form with my details
    Then I should see the confirmation message
