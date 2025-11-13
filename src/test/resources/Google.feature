Feature: User makes a Google search

  Scenario: Successful login with valid credentials
    Given user navigates to "https://www.google.com"
    When searches for text "supernova"
    Then user is displayed with google search button