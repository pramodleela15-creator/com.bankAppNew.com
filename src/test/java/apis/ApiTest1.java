package apis;


import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest1 {

    String baseUrl = "https://jsonplaceholder.typicode.com";

    // -------------------- HAPPY PATH TEST --------------------
    @Test
    public void testGetPost_HappyPath() {
        Response response = RestAssured
                .given()
                .baseUri(baseUrl)
                .when()
                .get("/posts/1")
                .then()
                .extract()
                .response();

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("userId"));
        Assert.assertNotNull(response.jsonPath().get("title"));

        System.out.println("Happy Path Response:");
        System.out.println(response.prettyPrint());
    }

    // -------------------- NEGATIVE TEST --------------------
    @Test
    public void testGetPost_InvalidId_NegativeCase() {
        Response response = RestAssured
                .given()
                .baseUri(baseUrl)
                .when()
                .get("/posts/99999")
                .then()
                .extract()
                .response();

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 404);
        Assert.assertEquals(response.getBody().asString().trim(), "{}");

        System.out.println("Negative Test Response:");
        System.out.println(response.prettyPrint());
    }
}
