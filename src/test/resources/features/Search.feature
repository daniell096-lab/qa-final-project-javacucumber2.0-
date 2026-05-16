Feature: Search

  Background:
    Given utilizatorul este logat

  Scenario: Search user
    When utilizatorul cauta "George"
    Then vede rezultate cu "George"