package screens;

import commons.MobilePageObject;
import org.openqa.selenium.By;


/*This file using for testcase with physical device*/
public class RedmiK40UiPage extends MobilePageObject {
    public By popup_PermissionMemory = By.xpath("//android.widget.LinearLayout[@resource-id='com.lbe.security.miui:id/parentPanel']");
    public By btn_OnlyUseApp = By.xpath("//android.widget.Button[@resource-id='com.lbe.security.miui:id/permission_allow_foreground_only_button']");

    public boolean verify_Popup_PermissionMemory_Displayed() {
        return waitElementVisible(popup_PermissionMemory);
    }

    public void click_Button_OnlyUseApp() {
        tapOnElement(btn_OnlyUseApp);
    }

    public boolean verify_Popup_PermissionMemory_Invisible() {
        return waitElementInvisible(popup_PermissionMemory);
    }
}
