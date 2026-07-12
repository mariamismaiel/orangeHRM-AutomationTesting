package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonReader;
import utils.RandomDataGenerator;

public class AdminTest extends BaseTest {

    @BeforeClass(alwaysRun = true)
    public void prepareData() {
        testData = new JsonReader("AdminData");
    }

    @Test(description = "Verify adding and deleting a system user")
    public void verifyAddAndDeleteUser() {

        //Login
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        AdminPage adminPage = loginPage
                .login(
                        testData.getJsonData("login.username"),
                        testData.getJsonData("login.password")
                )
                .openAdminPage();

        int recordsBefore = adminPage.getRecordsCount();

        String username = RandomDataGenerator.generateRandomString();

        //Add New User
        adminPage.addUser(
                testData.getJsonData("newUser.role"),
                testData.getJsonData("newUser.employeeName"),
                testData.getJsonData("newUser.status"),
                username,
                testData.getJsonData("newUser.password")
        );

        Assert.assertTrue(adminPage.isSuccessMessageDisplayed(), "Success message is not displayed after adding a user");
        int recordsAfterAdd = adminPage.getRecordsCount();

        Assert.assertEquals(
                recordsAfterAdd,
                recordsBefore + 1,
                "Record count didn't increase after adding user."
        );

        adminPage.searchUser(username);

        Assert.assertTrue(
                adminPage.isUserFound(username),
                "Added user was not found."
        );

        //Delete User
        dashboardPage.openAdminPage();
        adminPage.searchUser(username);

        Assert.assertTrue(
                adminPage.isUserFound(username),
                "Added user was not found."
        );
        adminPage.deleteUser();
        Assert.assertTrue(
                adminPage.isSuccessMessageDisplayed(),
                "Success message is not displayed after deleting a user"
        );
        dashboardPage.openAdminPage();
        int recordsAfterDelete = adminPage.getRecordsCount();

        Assert.assertEquals(
                recordsAfterDelete,
                recordsBefore,
                "Record count didn't decrease after deleting user."
        );
    }
}