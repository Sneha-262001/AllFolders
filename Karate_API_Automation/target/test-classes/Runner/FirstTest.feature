Feature: Sample API test

Scenario: First sample GET API

Given url 'https://jsonplaceholder.typicode.com/users'
When method GET
Then status 200
