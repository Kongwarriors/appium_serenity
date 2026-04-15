package screens;

import commons.MobilePageObject;
import org.openqa.selenium.By;

/*This file using for testcase with physical device*/
public class ImageScreenPage extends MobilePageObject {
    private final By img_ImageScreen = By.xpath(" //android.widget.ImageView[@resource-id='com.apk_devops_apk_dev_free:id/gifImageView']");

    public boolean verify_ImageScreen_Displayed() {
        return waitElementVisible(img_ImageScreen);
    }

}
