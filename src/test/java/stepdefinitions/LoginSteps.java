package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.SearchPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("utilizatorul deschide pagina de login")
    public void openLoginPage() {
        loginPage.openPage();
    }

    @When("utilizatorul se logheaza cu email valid si parola valida")
    public void loginValid() {
        loginPage.login("george.datcu@hotmail.com", "ParolaMeaSecreta");
    }

    @Then("utilizatorul ajunge pe homepage")
    public void verifyLogin() {
        System.out.println("Login cu succes");
    }

    public static class SearchSteps {

        SearchPage searchPage = new SearchPage();

        @When("utilizatorul cauta {string}")
        public void searchUser(String query) {

            searchPage.searchFor(query);

        }

        @Then("vede rezultate cu {string}")
        public void verifyResults(String expectedName) {

            searchPage.verifyResultContains(expectedName);

        }
    }
}