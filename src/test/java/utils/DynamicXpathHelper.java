package utils;

import org.openqa.selenium.By;

public class DynamicXpathHelper {
    //Set xPath nếu chỉ có một vị trí %s
    public static By setXpath(By locator, String s){
        String xPath = locator.toString().replace("By.xpath: ","");
        locator = By.xpath(String.format(xPath,s));
        return locator;
    }

    //Set xPath cho tất cả vị trí là %s cùng lúc
    public static By setXpath(By locator, String... args){
        String xPath = locator.toString().replace("By.xpath: ","");
        for(String arg : args){
            xPath = xPath.replaceFirst("%s", arg);
        }
        locator = By.xpath(xPath);
        return locator;
    }
}
