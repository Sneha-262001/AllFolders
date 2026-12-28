Feature: Sample API for query
Background:
Given url 'https://jsonplaceholder.typicode.com'
Scenario:
Test api using query params

Given path '/posts'
And param userId = 1
When method GET
Then status 200