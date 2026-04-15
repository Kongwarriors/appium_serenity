package screens;

import commons.MobilePageObject;
import org.openqa.selenium.By;
import utils.DynamicXpathHelper;

/*This file using for testcase with physical device*/
public class HomePage extends MobilePageObject {
    //Warning Popup
    private final By popup_Warning = By.xpath("//android.widget.LinearLayout[@resource-id='android:id/parentPanel']");
    //Button Ok in Popup
    private final By btn_OkInPopup = By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    //Link label CodeExample
    //private final By lbl_CodeExample = By.xpath("//android.widget.TextView[@resource-id='com.apk_devops_apk_dev_free:id/mainTitle' and @text='Code Examples']");
    //Block Element Link: Code Examples, Search in app, What is new?, Unlock Features, ...
    private final By lbl_BlockElementLink = By.xpath("//android.widget.TextView[@text='%s']");

    public boolean verify_PopupWarning_Displayed() {
        return waitElementVisible(popup_Warning);
    }

    public void click_ButtonOkInPopup() {
        tapOnElement(btn_OkInPopup);
    }

    public void click_BlockElementLink(String text) {
        tapOnElement(DynamicXpathHelper.setXpath(lbl_BlockElementLink, text));
    }
}
