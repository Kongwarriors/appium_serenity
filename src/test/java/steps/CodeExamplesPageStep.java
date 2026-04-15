package steps;

import net.serenitybdd.annotations.Step;
import screens.CodeExamplesPage;

public class CodeExamplesPageStep {
    CodeExamplesPage codeExamplesPage;

    @Step("Swipe up at Code Examples Page")
    public void swipeUp() {
        codeExamplesPage.swipeToUp();
    }

    @Step("Swipe down at Code Examples Page")
    public void swipeDown() {
        codeExamplesPage.swipeToDown();
    }
}
