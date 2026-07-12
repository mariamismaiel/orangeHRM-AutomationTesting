package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class ElementActions {

    private final WebDriver driver;
    private final WaitUtils wait;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    public void click(By locator) {
        wait.waitForClickable(locator).click();
    }

    public void type(By locator, String text) {

        WebElement element = wait.waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return wait.waitForVisibility(locator).getText().trim();
    }

    public boolean isDisplayed(By locator) {
        try {
            return wait.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectFromDropdown(By locator, String optionText) {

        WebElement element = wait.waitForClickable(locator);

        element.click();
        By option = By.xpath("//div[@role='option']//span[normalize-space()='" + optionText + "']");

        click(option);

    }
    public void selectFromAutoComplete(By inputLocator,
                                       By resultLocator,
                                       String value) {

        WebElement input = wait.waitForVisibility(inputLocator);

        input.clear();
        input.sendKeys(value);

        wait.waitForClickable(resultLocator).click();
    }
    public int getElementCount(By locator) {
         return wait.waitForVisibility(locator).findElements(locator).size();
    }
    public String getUrlText()
    {
        return driver.getCurrentUrl();
    }
}