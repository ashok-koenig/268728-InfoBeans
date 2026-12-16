Feature: The HTTP contract of the enrolment API
  The web layer turns HTTP into service calls and service results into HTTP.
  The enrolment service is replaced by a mock: there is no database and no real service.

  Scenario: A valid request creates the enrolment
    Given the service enrols "asha@mail.example" in course 1 as enrolment 5 for 499.00
    When the client enrols "asha@mail.example" in course 1
    Then the response status is 201
    And the Location header is "/api/enrollments/5"
    And the response field "amountPaid" is 499.00

  Scenario: An invalid request never reaches the service
    When the client posts this body
      """
      {"courseId":0,"studentEmail":"not-an-email"}
      """
    Then the response status is 400
    And the response is a problem detail
    And the service was never asked to enrol anyone