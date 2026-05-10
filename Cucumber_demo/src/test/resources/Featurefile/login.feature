Feature:Login to HRM Application

@Valid credentials
Scenario:Login with valid credentials

Given user is on the home page
When the user enters username as "Admin"
When the enters password as "admin123"
Then the user should be able to login successfully.