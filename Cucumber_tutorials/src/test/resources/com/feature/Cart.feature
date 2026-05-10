Feature:Add products to cart by search

@search
Scenario:Add products to cart by valid search
Given the user launched the application
When the user enters the valid keyword in search bar
|Mac   |
|Iphone|
Then user is able to view and add the product to cart successfully
