package definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Steps;
import steps.HomePageStep;
import steps.ImageScreenPageStep;
import steps.RedmiK40UiPageStep;

public class BackgroundDef {
    @Steps
    private HomePageStep homePageStep;
    @Steps
    private ImageScreenPageStep imageScreenPageStep;
    @Steps
    private RedmiK40UiPageStep redmiK40UiPageStep;

    @Given("I have opened the Android Source Code Examples App")
    public void iOpenAndroidSourceCodeExamplesApp() {
        imageScreenPageStep.openAndroidSourceCodeExamplesApp();
    }

    @And("I click button OK in warning pop up")
    public void iClickButtonOKInWarningPopUp() {
        homePageStep.clickButtonOKInWarningPopUp();
    }

    @And("I click button only use app")
    public void iClickOnButtonOnlyUseApp() {
        redmiK40UiPageStep.clickOnButtonOnlyUseApp();
    }

    @Then("I verify System popup is invisible")
    public void iVerifySystemPopupIsInvisible() {
        redmiK40UiPageStep.verifyPermissionPopupIsInvisible();
    }
}
