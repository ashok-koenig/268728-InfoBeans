Feature: What a student pays for a course
  A student pays the list price. The coupon STUDENT10 takes 10 percent off.

  Scenario: Without a coupon the student pays the list price
    Given a course that costs 499.00
    When a student enrols without a coupon
    Then the student pays 499.00

  Scenario Outline: The coupon decides the price
    Given a course that costs <listPrice>
    When a student enrols with the coupon "<coupon>"
    Then the student pays <price>

    Examples:
      | listPrice | coupon    | price  |
      | 499.00    | STUDENT10 | 449.10 |
      | 299.00    | STUDENT10 | 269.10 |
      | 499.00    | WRONG     | 499.00 |
