package definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import steps.CodeExamplesPageStep;
import steps.HomePageStep;

public class TestCodeExamplesDef {
    @Steps
    private HomePageStep homePageStep;
    @Steps
    private CodeExamplesPageStep codeExamplesPageStep;

    @When("I click link label {string}")
    public void iClickLinkLabelByNameLabel(String nameLabel) {
        homePageStep.clickLinkLabelByNameLabel(nameLabel);
    }

    @And("I swipe up at Code Examples Page")
    public void iSwipeUpAtCodeExamplesPage() {
        codeExamplesPageStep.swipeUp();
    }

    @And("I swipe down at Code Examples Page")
    public void iSwipeDownAtCodeExamplesPage() {
        codeExamplesPageStep.swipeDown();
    }
}
