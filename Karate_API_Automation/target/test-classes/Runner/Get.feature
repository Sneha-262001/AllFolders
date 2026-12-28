Feature: Get API Test
Background:
* url 'https://jsonplaceholder.typicode.com'
* header Accept = 'application/json'


Scenario: Get user by ID
Given path '/users/1'
When method GET
Then status 200