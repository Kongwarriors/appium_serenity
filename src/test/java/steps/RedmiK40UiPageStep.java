package steps;

import net.serenitybdd.annotations.Step;
import org.junit.Assert;
import screens.RedmiK40UiPage;

public class RedmiK40UiPageStep {
    RedmiK40UiPage redmiPage;

    @Step("Click button Only Use App")
    public void clickOnButtonOnlyUseApp() {
        Assert.assertTrue("Pop up permission memory didn't display", redmiPage.verify_Popup_PermissionMemory_Displayed());
        redmiPage.click_Button_OnlyUseApp();
    }

    @Step("Verify permission popup is invisible")
    public void verifyPermissionPopupIsInvisible() {
        Assert.assertTrue("Pop up permission memory didn't hidden", redmiPage.verify_Popup_PermissionMemory_Invisible());
    }
}
