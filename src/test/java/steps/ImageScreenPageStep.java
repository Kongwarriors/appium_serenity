package steps;

import net.serenitybdd.annotations.Step;
import org.junit.Assert;
import screens.ImageScreenPage;

public class ImageScreenPageStep {
    ImageScreenPage imageScreenPage;

    @Step("Open Android Source Code Examples App")
    public void openAndroidSourceCodeExamplesApp() {
        Assert.assertTrue("Image Screen didn't display", imageScreenPage.verify_ImageScreen_Displayed());
    }
}
