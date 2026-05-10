Feature:Login to Tutorialsninja

@validlogin
Scenario Outline::Login with valid credentials
Given the user launches the application
When the user clicks on the My account and chooses Login
When the user enters valid "<username>" and "<password>"
Then the user should be logged in sucessfully

Examples:
|username          |password|
|joshitha@gmail.com|12345   |