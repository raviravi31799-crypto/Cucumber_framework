Feature:Login to Demoblaze with Scenario Outline

@Invalidcredentials
Scenario Outline:Login with invalid credentials

Given the user launches the  application home page
When the user clicks on the login hyperlink
And the user enters invalid "<username>"  and invalid "<password>"
And  clicks on the login button
Then the user receives an "<alert message>"


Examples:
|username|password|alert message|
|Admi12  |12345   |"User does not exist."|
|Admin@5 |123456  |"Wrong password."|
|Admin@5 |        |"Please fill out Username and Password."|