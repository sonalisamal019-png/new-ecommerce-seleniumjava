Feature: End-to-End Shopping Journey Workflow

  Scenario Outline: Complete product purchase funnel up to payment stage
    Given the user launches the application
    Then the user verifies that the Home page loads successfully
    When the user navigates to the login page
    And logs in with valid credentials matching data key "validUser"
  
   # Then the user searches for product "Blue Top"
    And applies filters by navigating to the "Women > Tops" category
    And adds the product to the cart
    Then the user verifies the cart details are correct
    When the user proceeds to checkout up to the payment page
    Then user clicks on testcases
        And user clicks on Products "<product>"
    And logs out from the application
    Then the user closes the application
    Examples:
    |product|
    |Winter Top|
