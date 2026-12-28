Feature: sample api test with assertion
Scenario:
get api with assertions



Given url 'https://jsonplaceholder.typicode.com/users/1'
When method GET
Then status 200

And match response.id == 1
And match response.name == 'Leanne Graham'
And match response.username == '#notnull'