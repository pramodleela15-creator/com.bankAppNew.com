package apis;



import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest2 {

    @Test
    public void testPostHappyPath() {

        String requestBody = "{ \"name\": \"Leela\", \"role\": \"QA\" }";

        var response =
                RestAssured.given()
                        .baseUri("https://httpbin.org")
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                        .when()
                        .post("/post")
                        .then()
                        .extract()
                        .response();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("json.name"), "Leela");
        Assert.assertEquals(response.jsonPath().getString("json.role"), "QA");
    }
    
    @Test
    public void testInvalidEndpointNegative() {

        var response =
                RestAssured.given()
                        .baseUri("https://httpbin.org")
                        .when()
                        .get("/wrongEndpoint")
                        .then()
                        .extract()
                        .response();

        Assert.assertEquals(response.statusCode(), 404);
        Assert.assertTrue(response.asString().contains("Not Found"));
    }
}

