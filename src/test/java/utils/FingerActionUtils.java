package utils;

import io.appium.java_client.AppiumDriver;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;

public class FingerActionUtils {
    private final AppiumDriver driver;
    //========== ACTION WITH 1 FINGER =========//

    public FingerActionUtils(AppiumDriver driver) {
        this.driver = driver;
    }

    public void tapOnElement(WebElementFacade element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        Point centerOfElement = getCenterOfElement(location, size);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        /*Tạo chuỗi hành động với 1 ngón tay btheo một thứ tự xác định*/
        Sequence sequence = new Sequence(finger, 1);
        /*Thêm hành động di chuyển ngón tay đến vị trí cần tap vào chuỗi*/
        sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                centerOfElement.getX(), centerOfElement.getY()));
        /*Thêm hành động hạ ngón tay xuống vị trí cần tap vào chuỗi*/
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        /*Thêm hành động sau khi nhấn thì dừng lại một khoảng thời gian vào chuỗi*/
        sequence.addAction(new Pause(finger, Duration.ofMillis(200)));
        /*Thêm hành động nhấc ngón tay khỏi vị trí cần tap vào chuỗi*/
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        /*Yêu cầu driver thực hiện một chuoi hành động*/
        driver.perform(Collections.singletonList(sequence));
    }

    public void doubleTapOnElement(WebElementFacade elemnt) {
        Point location = elemnt.getLocation();

    }

    public void swipe(String direction) {
        int heightOfScreen = driver.manage().window().getSize().getHeight();
        int widthOfScreen = driver.manage().window().getSize().getWidth();

        Point start;
        Point end;

        switch (direction.toUpperCase()) {
            case "UP":
                start = new Point(widthOfScreen / 2, heightOfScreen * 3 / 4); // Tọa độ bắt đầu ở giữa dưới
                end = new Point(widthOfScreen / 2, heightOfScreen / 4); // Vuốt lên giữa trên
                break;
            case "DOWN":
                start = new Point(widthOfScreen / 2, heightOfScreen / 4); // Tọa độ bắt đầu ở giữa trên
                end = new Point(widthOfScreen / 2, heightOfScreen * 3 / 4); // Vuốt xuống giữa dưới
                break;
            case "LEFT":
                start = new Point(widthOfScreen * 3 / 4, heightOfScreen / 2); // Tọa độ bắt đầu ở bên phải
                end = new Point(widthOfScreen / 4, heightOfScreen / 2); // Vuốt trái đến giữa
                break;
            case "RIGHT":
                start = new Point(widthOfScreen / 4, heightOfScreen / 2); // Tọa độ bắt đầu ở bên trái
                end = new Point(widthOfScreen * 3 / 4, heightOfScreen / 2); // Vuốt phải đến giữa
                break;
            default:
                throw new IllegalArgumentException(direction + "is invalid. Please choose value in file src/test/java/utils/DirectionConstant");
        }
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        /*Tao một chuỗi hành động thực hiện với một ngón tay*/
        Sequence sequence = new Sequence(finger, 1);
        /*Thêm hành động di chuyển đến điểm cần swipe*/
        sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), start.getX(), start.getY()));
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(new Pause(finger, Duration.ofMillis(200)));
        sequence.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), end.getX(), end.getY()));
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(sequence));
    }

    //========== ACTION WITH 2 FINGER ==========//
    public void zoom(String direction) {
        int heightOfScreen = driver.manage().window().getSize().getHeight();
        int widthOfScreen = driver.manage().window().getSize().getWidth();

        Point finger1Start = new Point(widthOfScreen / 2 - 100, heightOfScreen / 2);
        Point finger2Start = new Point(widthOfScreen / 2 + 100, heightOfScreen / 2);

        Point finger1End;
        Point finger2End;

        switch (direction) {
            case "ZOOM_IN":
                finger1End = new Point(widthOfScreen / 2 - 50, heightOfScreen / 2);
                finger2End = new Point(widthOfScreen / 2 + 50, heightOfScreen / 2);
                break;
            case "ZOOM_OUT":
                finger1End = new Point(widthOfScreen / 4, heightOfScreen / 4);
                finger2End = new Point((widthOfScreen * 3 / 4), (heightOfScreen * 3 / 4));
                break;
            default:
                throw new IllegalArgumentException(direction + "is invalid. Please choose ZOOM_IN or ZOOM_OUT");
        }
        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");

        Sequence finger1Action = new Sequence(finger1, 1);
        Sequence finger2Action = new Sequence(finger2, 2);

        // Thực hiện hành động zoom với ngón tay thứ nhất
        finger1Action.addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), finger1Start.getX(), finger1Start.getY()));
        finger1Action.addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        finger1Action.addAction(new Pause(finger1, Duration.ofMillis(200)));
        finger1Action.addAction(finger1.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), finger1End.getX(), finger1End.getY()));
        finger1Action.addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Thực hiện hành động zoom với ngón tay thứ hai
        finger2Action.addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), finger2Start.getX(), finger2Start.getY()));
        finger2Action.addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        finger2Action.addAction(new Pause(finger2, Duration.ofMillis(200)));
        finger2Action.addAction(finger2.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), finger2End.getX(), finger2End.getY()));
        finger2Action.addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        // Thực hiện cả hai chuỗi hành động cùng lúc
        driver.perform(Arrays.asList(finger1Action, finger2Action));
    }

    //========== METHOD SUPPORT OTHER METHOD =========//
    private Point getCenterOfElement(Point location, Dimension size) {
        return new Point(location.getX() + size.getWidth() / 2,
                location.getY() + size.getHeight() / 2);
    }

}
