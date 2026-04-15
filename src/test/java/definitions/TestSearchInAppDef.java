package definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Steps;
import steps.SearchInAppPageStep;

public class TestSearchInAppDef {
    @Steps
    private SearchInAppPageStep searchInAppPageStep;

    @And("I enter {string} to search text box")
    public void iEnterKeywordToSearchTextBox(String keyword) {
        searchInAppPageStep.enterKeywordToSearchTextBox(keyword);
    }

    @Then("I verify block {string} is displayed")
    public void iVerifyBlockIsDisplayed(String name) {
        searchInAppPageStep.verifyResultIsDisplayed(name);
    }
}
