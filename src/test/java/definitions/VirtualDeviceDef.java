package definitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import net.serenitybdd.annotations.Steps;
import steps.SettingHomePageStep;

public class VirtualDeviceDef {
    @Steps
    private SettingHomePageStep settingHomePageStep;

    @Given("I have opened the Android Settings app")
    public void iHaveOpenedTheAndroidSettingsApp() {
    }

    @And("I swipe to up at Setting Home Page")
    public void iSwipeToUpAtSettingHomePage() {
        settingHomePageStep.swipeToUp();
    }

    @And("I swipe to down at Setting Home Page")
    public void iSwipeToDownAtSettingHomePage() {
        settingHomePageStep.swipeToDown();
    }

    @And("I click on the search bar in the Settings app")
    public void iClickOnTheSearchBarInTheSettingsApp() {
        settingHomePageStep.clickSearchBar();
    }
}
