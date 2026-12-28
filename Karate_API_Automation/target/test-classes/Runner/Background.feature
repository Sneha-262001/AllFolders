Feature: Test using background

#get with background and path 

Background:
Given  url 'https://jsonplaceholder.typicode.com'

Scenario:
Test the api using background

Given path '/users/1'
When method GET
Then status 200


Scenario:
Get with additional information

Given path '/users/2'
When method GET
Then  status 200
And print response
And print responseCookies