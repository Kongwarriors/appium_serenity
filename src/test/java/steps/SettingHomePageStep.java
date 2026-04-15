package steps;

import net.serenitybdd.annotations.Step;
import screens.SettingHomePage;

public class SettingHomePageStep {
    SettingHomePage settingHomePage;

    @Step("Click on Search bar")
    public void clickSearchBar() {
        //settingHomePage.tapSearchBar();
        settingHomePage.clickSearchBar();
    }

    @Step("Swipe to up at SearchHomePage")
    public void swipeToUp() {
        settingHomePage.swipeToUp();
    }

    @Step("Swipe to down at SearchHomePage")
    public void swipeToDown() {
        settingHomePage.swipeToDown();
    }
}
