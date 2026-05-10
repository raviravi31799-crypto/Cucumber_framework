Feature:Register using datatable in Tutorials ninja
 @valid
 Scenario:Register with required credentials
 Given the user is on the home page
 When the user clicks on the My account and selects Register
 When the user enters required datas and accepts the terms
 |Rajesh|Ram|leela@gmail.com|9192939495|ram@12|ram@12|
 Then the user should be able to create the account with a message
 |