package controllers;

import commons.MobilePageObject;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

public class AppiumServiceController {
    private static AppiumServiceController instance;
    private AppiumDriverLocalService service;
    private AppiumServiceBuilder builder;


    public AppiumServiceController getInstance() {
        if (instance == null) {
            instance = new AppiumServiceController();
        }
        return instance;
    }


    public void startService() {
        System.out.println("Start Appium service");
//        System.out.println("ANDROID_HOME located: " + MobilePageObject.getAndroidHome());
        try {
            builder = new AppiumServiceBuilder()
                    .withIPAddress("127.0.0.1")
                    .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                    .usingPort(4723);
            service = AppiumDriverLocalService.buildService(builder);
            service.start();
            System.out.println("Appium service started!");
        } catch (Exception e) {
            System.err.println("An error occured!");
            throw new RuntimeException(e);
        }
    }


    public void stopService() {
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("Stopping Appium service");
        }
    }
}

