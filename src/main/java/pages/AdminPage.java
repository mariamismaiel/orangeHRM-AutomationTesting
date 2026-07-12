package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    // Buttons

    private final By addButton =
            By.xpath("//button[normalize-space()='Add']");

    private final By saveButton =
            By.xpath("//button[@type='submit']");

    private final By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    private final By deleteButton =
            By.xpath("//i[contains(@class,'bi-trash')]");

    private final By confirmDeleteButton =
            By.xpath("//button[normalize-space()='Yes, Delete']");

    // Labels


    private final By recordsLabel = By.xpath("//div[@class='oxd-table-card']");
    // Add User

    private final By userRoleDropdown =
            By.xpath("(//div[contains(@class,'oxd-select-text oxd-select-text--active')])[1]");

    private final By statusDropdown =
            By.xpath("(//div[contains(@class,'oxd-select-text oxd-select-text--active')])[2]");

    private final By employeeNameTextBox =
            By.xpath("//input[@placeholder='Type for hints...']");

    private final By usernameTextBox =
            By.xpath("(//input[contains(@class,'oxd-input')])[2]");

    private final By passwordTextBox =
            By.xpath("(//input[@type='password'])[1]");

    private final By confirmPasswordTextBox =
            By.xpath("(//input[@type='password'])[2]");

    // Search

    private final By searchUsernameTextBox =
            By.xpath("(//input[contains(@class,'oxd-input')])[2]");
    private final By employeeSearchResult =
            By.xpath("(//div[@class='oxd-autocomplete-dropdown --positon-bottom']//span)[1]");
    private final By successMessage = By.xpath("//p[@class='oxd-text oxd-text--p oxd-text--toast-message oxd-toast-content-text']");
    public int getRecordsCount() {

       return actions.getElementCount(recordsLabel);
    }
    @Step("is user found")
    public boolean isUserFound(String username) {

        By user = By.xpath("//div[@role='table']//div[normalize-space()='" + username + "']");

        return actions.isDisplayed(user);
    }
    @Step("is success message displayed")
    public boolean isSuccessMessageDisplayed() {

        return actions.isDisplayed(successMessage);
    }
    public void clickAdd() {
        actions.click(addButton);
    }

    public void clickSave() {
        actions.click(saveButton);
    }

    public void selectUserRole(String role) {
        actions.selectFromDropdown(userRoleDropdown, role);
    }

    public void selectStatus(String status) {
        actions.selectFromDropdown(statusDropdown, status);
    }

    public void enterEmployeeName(String employeeName) {
        actions.selectFromAutoComplete(employeeNameTextBox, employeeSearchResult,employeeName );
    }

    public void enterUsername(String username) {
        actions.type(usernameTextBox, username);
    }

    public void enterPassword(String password) {
        actions.type(passwordTextBox, password);
    }

    public void confirmPassword(String password) {
        actions.type(confirmPasswordTextBox, password);
    }

    @Step("Add new user [Username={username}, Role={role}, Status={status}]")
    public void addUser(String role,
                        String employeeName,
                        String status,
                        String username,
                        String password) {

        clickAdd();

        selectUserRole(role);

        enterEmployeeName(employeeName);

        selectStatus(status);

        enterUsername(username);

        enterPassword(password);

        confirmPassword(password);

        clickSave();
    }
    @Step("Search for user '{username}'")
    public void searchUser(String username) {

        actions.type(searchUsernameTextBox, username);

        actions.click(searchButton);

    }

    @Step("Delete user ")
    public void deleteUser() {

        actions.click(deleteButton);
        actions.click(confirmDeleteButton);

    }

}