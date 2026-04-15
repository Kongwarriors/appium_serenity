package steps;

import net.serenitybdd.annotations.Step;
import screens.SearchInAppPage;

public class SearchInAppPageStep {
    SearchInAppPage searchInAppPage;

    @Step("Enter {string} to search text box")
    public void enterKeywordToSearchTextBox(String keyword) {
        searchInAppPage.enterKeywordToSearchTextBox(keyword);
    }

    @Step("Verify result is displayed")
    public void verifyResultIsDisplayed(String name) {
        searchInAppPage.verifyResultSearchIsDisplayed(name);
    }
}
