Feature: User Sign-In
  As a registered customer
  I want to sign in with valid credentials
  So that I can view my dashboard

  @smoke @auth
  Scenario Outline: Sign-in outcome matches credential validity
    Given a user with email "<email>" and password "<password>"
    When they submit the sign-in form
    Then the response outcome should be "<outcome>"

    Examples:
      | email              | password    | outcome        |
      | qa@example.com     | ValidPass#1 | dashboard_open |
      | qa@example.com     | WrongPass   | auth_error_401 |
      |                    | ValidPass#1 | field_required |
