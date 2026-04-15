package commons;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.StartsActivity;
import io.appium.java_client.ios.IOSDriver;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.jetbrains.annotations.NotNull;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DirectionConstant;
import utils.FingerActionUtils;
import utils.TimeOutConstant;

import java.time.Duration;

public class MobilePageObject extends PageObject {
    private static String ANDROID_HOME;
    protected AppiumDriver driver = mobileDriver();
    private final FingerActionUtils fingerAction = new FingerActionUtils(mobileDriver());

    /*If u want write to log file. Using next line.
    private static final Logger logger = LoggerFactory.getLogger(MobilePageObject.class);*/
    public AppiumDriver mobileDriver() {
        this.driver = (AppiumDriver) ((WebDriverFacade) getDriver()).getProxiedDriver();
        return this.driver;
    }

    public String getCurrentActivity() {
        return ((StartsActivity) this.driver).currentActivity();
    }

    public static String getAndroidHome() {
        if (ANDROID_HOME != null) {
            ANDROID_HOME = System.getenv("ANDROID_HOME");
        } else {
            throw new RuntimeException("Variable ANDROID_HOME is not exist. Please check and setup!");
        }
        return ANDROID_HOME;
    }

    //========== SET UP TIMEOUT FOR WAIT ==============//
    /*Set thời gian chờ tối đa = timeout*/
    @NotNull
    public WebDriverWait getWebDriverWait(int timeout) {

        return new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
    }

    /*Set thời gian cho fluent wait
    timeout1 = thời gian chờ tối đa
    timeout2 = thời gian polling (tần suất)*/
    @NotNull
    public WebDriverWait getWebDriverWait(int timeout1, int timeout2) {
        return new WebDriverWait(getDriver(), Duration.ofMillis(timeout1), Duration.ofMillis(timeout2));
    }

    /* =================CUSTOM WAIT CONDITIONS=================
     * Mô tả: Custom lại wait theo từng điều kiện cụ thể:
     * - visibilityOfElementLocated: phần tử hiển thị
     * - invisibilityOfElementLocated: phần tử biến mất
     * - elementToBeClickable: phần tử có thể click được*/
    public void waitForElementVisible(By by) {
        WebDriverWait wait = getWebDriverWait(TimeOutConstant.TIMEOUT_SEARCH, TimeOutConstant.TIMEOUT_POLLING);
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public void waitForElementInvisible(By by) {
        WebDriverWait wait = getWebDriverWait(TimeOutConstant.TIMEOUT_SEARCH, TimeOutConstant.TIMEOUT_POLLING);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    public void waitForElementClickable(By by) {
        WebDriverWait wait = getWebDriverWait(TimeOutConstant.TIMEOUT_SEARCH, TimeOutConstant.TIMEOUT_POLLING);
        wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    //Đợi phần tử xuất hiện
    public boolean waitElementVisible(By by) {
        try {
            waitForElementVisible(by);
            return true;
        } catch (TimeoutException e) {
            System.out.println("Timeout limited with element have locate " + by + ".Element isn't visible");
            return true;
        }
    }

    //Đợi phần tử bien mất
    public boolean waitElementInvisible(By by) {
        try {
            waitForElementInvisible(by);
            return true;
        } catch (TimeoutException e) {
            System.out.println("Timeout limited with element have locate " + by + ".Element isn't invisible");
            return true;
        }
    }

    public boolean waitElementClickable(By by) {
        try {
            waitForElementClickable(by);
            return true;
        } catch (TimeoutException e) {
            System.out.println("Timeout limited with element have locate " + by + ".Element isn't clickable");
            return true;
        }
    }


    //========== CUSTOM USER ACTION ==========//
    /*Nhap text*/
    public void enterToElement(String text, By locator) {
        if (waitElementVisible(locator)) {
            WebElementFacade element = find(locator);
            element.click();
            element.clear();
            System.out.println("\nText input is: " + text + "\n");
            element.sendKeys(text);
        } else {
            /*Example for write log:
            logger.error("Element with locator: {} isn't visible. Unable to input text: {}", locator, text);*/
            Assert.fail("Element with locator: " + locator + " isn't visible. Unable to input text: " + text);
        }
    }

    /*Ẩn bàn phím
    Do version Appium cao > 7.x.x
    ==> dẫn đến việc phải sử dụng hideKeyBoard() thông qua từng loại driver cụ thể*/
    public void hideKeyboardIfVisible() {
        try {
            if (this.driver instanceof AndroidDriver) {
                ((AndroidDriver) this.driver).hideKeyboard();
            } else if (this.driver instanceof IOSDriver) {
                ((IOSDriver) this.driver).hideKeyboard();
            }
        } catch (Exception e) {
            System.out.println("Error message: " + e);
        }
    }

    public void tapOnElement(By by) {
        if (waitElementVisible(by)) {
            System.out.println("Start tap on element");
            WebElementFacade element = find(by);
            System.out.println("Can find element");
            fingerAction.tapOnElement(element);
        } else {
            Assert.fail("Element with locator: " + by + " isn't visible.");
        }
    }

    public void tapOnCoordinate(int x, int y) {

    }

    public void swipeToRight() {
        fingerAction.swipe(String.valueOf(DirectionConstant.RIGHT));
    }

    public void swipeToLeft() {
        fingerAction.swipe(String.valueOf(DirectionConstant.LEFT));
    }

    public void swipeToUp() {
        fingerAction.swipe(String.valueOf(DirectionConstant.UP));
    }

    public void swipeToDown() {
        fingerAction.swipe(String.valueOf(DirectionConstant.DOWN));
    }

    public void scrollDown() {

    }

    public void scrollUp() {

    }

    public void zoomIn() {
        fingerAction.zoom(String.valueOf(DirectionConstant.ZOOM_IN));
    }

    public void zoomOut() {
        fingerAction.zoom(String.valueOf(DirectionConstant.ZOOM_OUT));
    }
}
