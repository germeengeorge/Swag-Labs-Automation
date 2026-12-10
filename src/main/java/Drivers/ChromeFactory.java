package Drivers;

import Utils.DataReader.PropertyReader;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory extends AbstractDriver{
    private ChromeOptions setOptions() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--remote-allow-origins=*");
    options.addArguments("--disable-notifications");
    options.addArguments("--disable-popup-blocking");
    options.addArguments("--disable-infobars");
    options.addArguments("--disable-extensions");
    options.addArguments("--disable-gpu");
    options.addArguments("--start-maximized");
    options.setAcceptInsecureCerts(true);
    options.setPageLoadStrategy(PageLoadStrategy.EAGER);
    if(PropertyReader.getProperty("executionType").equalsIgnoreCase("LocalHeadless")){
        options.addArguments("--headless");
    }
    return options;
}

    @Override
    public WebDriver createDriver() {
        return new ChromeDriver(setOptions());
    }
}
