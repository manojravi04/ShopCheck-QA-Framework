package api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class StoreApiTest {

    private final String BASE_URL = "https://dummyjson.com";

    @Test
    public void getAllProductsTest() {
        Response response = given().baseUri(BASE_URL).get("/products");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getList("products").size() > 0);
    }

    @Test
    public void getSingleProductTest() {
        Response response = given().baseUri(BASE_URL).get("/products/1");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        response.then().body(matchesJsonSchemaInClasspath("schemas/product.json"));
    }

    @Test
    public void paginationTest() {
        Response response = given().baseUri(BASE_URL).queryParam("limit", 5).queryParam("skip", 10).get("/products");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getList("products").size(), 5);
        Assert.assertEquals(response.jsonPath().getInt("skip"), 10);
    }

    @DataProvider
    public Object[][] unknownIds() {
        return new Object[][]{{"999999"}, {"abc"}};
    }

    @Test(dataProvider = "unknownIds")
    public void unknownProductTest(String id) {
        Response response = given().baseUri(BASE_URL).get("/products/" + id);

        Assert.assertEquals(response.getStatusCode(), 404);
        Assert.assertEquals(response.jsonPath().getString("message"), "Product with id '" + id + "' not found");
    }

    @Test
    public void invalidLoginTest() {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body("{\"username\": \"nobody\", \"password\": \"wrong\"}")
                .post("/auth/login");

        Assert.assertEquals(response.getStatusCode(), 400);
        Assert.assertEquals(response.jsonPath().getString("message"), "Invalid credentials");
        Assert.assertNull(response.jsonPath().get("accessToken"));
    }
}
