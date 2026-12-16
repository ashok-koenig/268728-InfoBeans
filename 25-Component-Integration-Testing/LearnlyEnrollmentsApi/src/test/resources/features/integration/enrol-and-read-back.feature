Feature: Enrolling in a Learnly course, end to end
  The whole application runs on a random port with a real database (H2 in memory).

  Background:
    Given an empty database with the two Learnly courses

  Scenario: A student enrols with a coupon and finds the enrolment again
    When "asha@mail.example" enrols in course 2 with coupon "STUDENT10"
    Then the API answers with status 201
    And the student was charged 269.10
    And the enrolment can be read back
    
  Scenario: A course that does not exist is a 404
    When "asha@mail.example" enrols in course 99
    Then the API answers with status 404