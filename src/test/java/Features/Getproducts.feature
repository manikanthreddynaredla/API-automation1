Feature: Get all the products using get API

Scenario: Verify the get API for the products
      Given when i hit the endpoint of get products api
      When I Pass URI in the request
      Then I should get response status as 200

  Scenario: Verify the rating of product
    Given when i hit the endpoint of get products api
    When I Pass URI in the request
    Then I should get product rate as <Firstproductrate>
    Example:
      |Firstproductrate|
      |3.9|