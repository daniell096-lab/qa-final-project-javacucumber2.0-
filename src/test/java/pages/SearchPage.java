package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class SearchPage {

    private By searchInput = By.name("q");

    private By resultsDropdown = By.className("search_results");

    public void searchFor(String query) {
        $(searchInput).setValue(query);
    }

    public void verifyResultContains(String expectedText) {
        $(resultsDropdown).shouldBe(visible);
        $(resultsDropdown).shouldHave(text(expectedText));
    }
}