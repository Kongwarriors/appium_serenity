package definitions;

import controllers.AppiumServiceController;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

public class CucumberHook {
    static AppiumServiceController appiumServiceController;

    @BeforeAll
    public static void startAppium() {
        System.out.println("1");
        appiumServiceController = new AppiumServiceController().getInstance();
        appiumServiceController.startService();
    }

    @AfterAll
    public static void stopAppium() {
        appiumServiceController.stopService();
    }
}
