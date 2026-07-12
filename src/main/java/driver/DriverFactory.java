package driver;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {

    private DriverFactory() {
    }

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initializeDriver() {

        if (driver.get() == null) {


            ChromeOptions options = new ChromeOptions();

            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");

            if (ConfigReader.isHeadless()) {
                options.addArguments("--headless=new");
            }

            driver.set(new ChromeDriver(options));

            getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}