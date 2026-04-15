package screens;

import commons.MobilePageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.junit.Assert;
import org.openqa.selenium.By;
import utils.DynamicXpathHelper;

/*This file using for testcase with physical device*/
public class SearchInAppPage extends MobilePageObject {
    private final By txt_Search = By.xpath("//android.widget.EditText[@resource-id='com.apk_devops_apk_dev_free:id/search_view']");
    private final By lbl_ReusltSearch = By.xpath("//android.widget.TextView[@resource-id='com.apk_devops_apk_dev_free:id/mainTitle' and @text='%s']");

    public void enterKeywordToSearchTextBox(String keyword) {
        enterToElement(keyword, txt_Search);
    }

    public void verifyResultSearchIsDisplayed(String name) {
        By lbl_ResultSearchUpdate = DynamicXpathHelper.setXpath(lbl_ReusltSearch, name);
        if (waitElementVisible(lbl_ResultSearchUpdate)) {
            WebElementFacade element = find(lbl_ResultSearchUpdate);
            Assert.assertEquals("Result have incorrect name", element.getText(), name);
        } else {
            Assert.fail("Result isn't displayed");
        }
    }
}
