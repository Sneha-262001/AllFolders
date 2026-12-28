Feature: Test using background
Background:
Given  url 'https://jsonplaceholder.typicode.com'

Scenario:
Test the api using path parameters

* def id = 1

Given path '/users/'+id
When method GET
Then status 200