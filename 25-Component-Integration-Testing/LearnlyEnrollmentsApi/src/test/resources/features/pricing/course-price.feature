Feature: What a student pays for a course
  A student pays the list price. The coupon STUDENT10 takes 10 percent off.

  Scenario: Without a coupon the student pays the list price
    Given a course that costs 499.00
    When a student enrols without a coupon
    Then the student pays 499.00

  Scenario: The coupon decides the price
    Given a course that costs 499.00
    When a student enrols with the coupon "STUDENT10"
    Then the student pays 449.10
