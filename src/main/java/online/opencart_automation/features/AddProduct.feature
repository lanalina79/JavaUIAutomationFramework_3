Feature: AddProduct

  Background:
    Given the HomePage is accessed
    And user is logged in with configured credentials

  Scenario Outline: Successful adding the product in the user's cart
    When "<product_name>" from HomePage is clicked
    Then "<product_name>" page is displayed
    When the "AddToCartButton" button from "ProductPage" is clicked
    Then product is added to the cart
    Examples:
      | product_name     |
      | Nokia lumia 1520 |
      | Sony vaio i7     |
      | Sony xperia z5   |

