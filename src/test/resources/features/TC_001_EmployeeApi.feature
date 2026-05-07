Feature: Test End to End Employee APIs

  Scenario: Create new Employee
    When user create new employee without authentication
    Then user validate response first name should be string type
    And user validate response content type should be "application/json"
    And user validate response json schema

  Scenario: retrieve all Employees
    When user retrieve all employees without authentications
    Then user validate status code should be 200
    And user validate status line should be "200 OK"
    And user validate response time should be below 5000
    And user validate response content type headers
    And user validate get all employee response 	schema

@Test
  Scenario: Retrieve all Employee as per conditions
    When user retrieve all employees as per "city" and "mumbai" value but without authentications
    Then user validate status code should be 200
    And user validate status line should be "200 OK"
    And user validate response time should be below 5000
    And user validate all employee city should be "mumbai"
    And user validate "deepali" employee city should be "mumbai"
    And user validate response content type headers
    And user validate get all employee response 	schema

  Scenario: retrieve Employees as per id
    When user retrieve employees as per id but without authentications
    Then user validate status code should be 200
    And user validate status line should be "200 OK"
    And user validate response time should be below 5000
    And user validate "chetan" last name should be "patil"
    And user validate response content type headers
    And user validate get employee response schema
