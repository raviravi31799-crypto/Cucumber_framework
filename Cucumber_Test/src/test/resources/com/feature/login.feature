Feature:Login to Demoblaze

Description: This feature deals with login functionality with valid and invalid credentials.

Background:
Given the user launches the  application
When the user clicks on the login link

@Validcredentials
Scenario:Login with valid credentials

When the user enters valid username  and valid password
And the user clicks on the login button 
Then the user should be able to login successfully and the Welcome message with username should be appeared



@Invalidlogin @valid @Jo
Scenario:Login with invalid username 

When the user enters invalid username "Admi12" and valid password "12345"
And the user clicks the login button
Then the user should be able to receive an alert "User name does not  exist."



@Invalidcredentials
Scenario:Login with invalid password

When the user enters valid username as "Admin@5" and password as "123456"
And the user clicks the login button
Then the user should receive an alert "Wrong password."

@Invalid
Scenario:Login without credentials

When the user clicks on login button without entering credentials
Then application should raise an alert "Please fill out Username and Password."
