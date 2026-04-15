package screens;

import commons.MobilePageObject;
import org.openqa.selenium.By;

/*This file using for testcase with virtual device*/
public class SettingHomePage extends MobilePageObject {
    private final By txt_SearchBar = By.xpath("//android.view.ViewGroup[@resource-id='com.android.settings:id/search_action_bar']");

    public SettingHomePage() {
        if (driver == null) {
            mobileDriver();
        }
    }

    public void tapSearchBar() {
        tapOnElement(txt_SearchBar);
    }

    public void clickSearchBar() {
        driver.findElement(txt_SearchBar).click();
    }
}
