package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By adminTab =
            By.xpath("//span[text()='Admin']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open Admin Page")
    public AdminPage openAdminPage() {

        actions.click(adminTab);

        return new AdminPage(driver);

    }

}