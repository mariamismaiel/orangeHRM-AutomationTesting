package tests;

import api.CandidateApi;
import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.JsonReader;

public class CandidateApiTest extends BaseTest {
    protected JsonReader adminData;


    @BeforeClass(alwaysRun = true)
    public void prepareData() {

        testData = new JsonReader("CandidateData");
       adminData= new JsonReader("AdminData");

    }


    @Test(description = "Verify adding and deleting candidate through API")
    public void verifyAddAndDeleteCandidate() {


        LoginPage loginPage = new LoginPage(driver);


        loginPage.login(
                adminData.getJsonData("login.username"),
                adminData.getJsonData("login.password")
        );


        String cookie =
                driver.manage()
                        .getCookieNamed("orangehrm")
                        .getValue();



        CandidateApi candidateApi =
                new CandidateApi(cookie);



        Response createResponse =
                candidateApi.createCandidate(
                        testData.getJsonContent()
                );

        createResponse.then().log().all();
        Assert.assertEquals(
                createResponse.statusCode(),
                200
        );


        int candidateId =
                createResponse
                        .jsonPath()
                        .getInt("data.id");



        Response deleteResponse =
                candidateApi.deleteCandidate(candidateId);

        deleteResponse.then().log().all();
        Assert.assertEquals(
                deleteResponse.statusCode(),
                200
        );

    }

}