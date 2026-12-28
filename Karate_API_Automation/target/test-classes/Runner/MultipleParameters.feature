Feature: Multiple Path Parameters

Background:
    Given url 'https://jsonplaceholder.typicode.com'

Scenario: Multiple path parameters

    * def userId = 1
    * def postId = 5

    Given path '/users', userId, 'posts', postId
    When method GET
    Then status 404
    And print response