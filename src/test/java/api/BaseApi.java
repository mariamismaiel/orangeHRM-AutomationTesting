package api;


import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;


public class BaseApi {


    protected RequestSpecification request;


    public BaseApi(String cookie){


        RestAssured.baseURI = ApiRoutes.BASE_URL;


        request =
                RestAssured
                        .given()
                        .header("Accept","application/json")
                        .header("Content-Type","application/json")
                        .cookie("orangehrm",cookie);

    }

}