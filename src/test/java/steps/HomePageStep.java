package steps;

import net.serenitybdd.annotations.Step;
import org.junit.Assert;
import screens.HomePage;

public class HomePageStep {
    HomePage homePage;

    @Step("Click OK button in warning pop-up")
    public void clickButtonOKInWarningPopUp() {
        Assert.assertTrue("Pop up warning didn't display", homePage.verify_PopupWarning_Displayed());
        homePage.click_ButtonOkInPopup();
    }

    @Step("Click link label {name_label}")
    public void clickLinkLabelByNameLabel(String nameLabel) {
        homePage.click_BlockElementLink(nameLabel);
    }
}
