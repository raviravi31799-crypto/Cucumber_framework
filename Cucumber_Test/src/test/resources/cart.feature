Feature: Adding product Cart 

Description:This feature is about the cart funtionality

Background:
Given the user is on the welcome page with products

@Addproduct
Scenario:Add product to the cart
When the user finds the desired product and clicks on it
Then the user should be navigated to the product view page 