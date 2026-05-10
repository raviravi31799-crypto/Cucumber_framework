Feature: Login with DataTable

@Validlogin
Scenario:Login with valid credentials with datatable

Given the user launches Demoblaze application
When the user clicks Login
When the user passes valid "<username>" and valid "<password>"
             |Admin@5|12345|
And clicks Login button
Then the user is logged in to the application successfully.
