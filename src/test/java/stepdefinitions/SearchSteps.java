package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.LoginPage;
import pages.SearchPage;

public class SearchSteps {

    SearchPage searchPage = new SearchPage();
    LoginPage loginPage = new LoginPage();

    @Given("utilizatorul este logat")
    public void utilizatorulEsteLogat() {

        loginPage.openPage();
        loginPage.login(
                "george.datcu@hotmail.com",
                "ParolaMeaSecreta"
        );
    }

    @When("utilizatorul cauta {string}")
    public void searchUser(String query) {
        searchPage.searchFor(query);
    }

    @Then("vede rezultate cu {string}")
    public void verifyResults(String expectedName) {
        searchPage.verifyResultContains(expectedName);
    }
}