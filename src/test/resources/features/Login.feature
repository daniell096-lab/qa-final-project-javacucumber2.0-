Feature: Login

  Background:
    Given utilizatorul deschide pagina de login

  Scenario: Login valid
    When utilizatorul se logheaza cu email valid si parola valida
    Then utilizatorul ajunge pe homepage


  Scenario Outline: Login invalid
    When utilizatorul introduce emailul "<email>"
    And utilizatorul introduce parola "<password>"
    Then apare mesajul "Email or password was incorrect"

    Examples:
      | email | password |
      | test@test.com | gresit123 |
      | abc@test.com | parola123 |

  Scenario: Register using Data Table

    When completeaza formularul:
      | First Name | Last Name | Email | Password |
      | Ion | Popescu | ion@test.com | pass123 |
    Then formularul este completat cu succes