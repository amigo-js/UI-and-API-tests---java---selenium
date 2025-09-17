package com.automation.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class ReqResApiTest {

    private static final String BASE_URL = "https://reqres.in/api";
    private static final String API_KEY = "reqres-free-v1";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void testGetUsersList() {
        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .when()
            .get("/users?page=2")
            .then()
            .statusCode(200)
            .extract()
            .response();

        Assert.assertEquals(response.jsonPath().getInt("page"), 2);
        Assert.assertEquals(response.jsonPath().getInt("per_page"), 6);
        Assert.assertEquals(response.jsonPath().getInt("total"), 12);
        Assert.assertEquals(response.jsonPath().getInt("total_pages"), 2);
        Assert.assertNotNull(response.jsonPath().getList("data"));
    }

    @Test
    public void testGetSingleUser() {
        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .when()
            .get("/users/2")
            .then()
            .statusCode(200)
            .extract()
            .response();

        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        Assert.assertEquals(response.jsonPath().getString("data.email"), "janet.weaver@reqres.in");
        Assert.assertEquals(response.jsonPath().getString("data.first_name"), "Janet");
        Assert.assertEquals(response.jsonPath().getString("data.last_name"), "Weaver");
    }

    @Test
    public void testGetUserNotFound() {
        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .when()
            .get("/users/23")
            .then()
            .statusCode(404)
            .extract()
            .response();

        Assert.assertEquals(response.getStatusCode(), 404);
    }

    @Test
    public void testCreateUser() {
        Map<String, String> user = new HashMap<>();
        user.put("name", "John Doe");
        user.put("job", "Software Engineer");

        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .contentType("application/json")
            .body(user)
            .when()
            .post("/users")
            .then()
            .statusCode(201)
            .extract()
            .response();

        Assert.assertNotNull(response.jsonPath().getString("id"));
        Assert.assertEquals(response.jsonPath().getString("name"), "John Doe");
        Assert.assertEquals(response.jsonPath().getString("job"), "Software Engineer");
        Assert.assertNotNull(response.jsonPath().getString("createdAt"));
    }

    @Test
    public void testUpdateUser() {
        Map<String, String> user = new HashMap<>();
        user.put("name", "Jane Smith");
        user.put("job", "Product Manager");

        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .contentType("application/json")
            .body(user)
            .when()
            .put("/users/2")
            .then()
            .statusCode(200)
            .extract()
            .response();

        Assert.assertEquals(response.jsonPath().getString("name"), "Jane Smith");
        Assert.assertEquals(response.jsonPath().getString("job"), "Product Manager");
        Assert.assertNotNull(response.jsonPath().getString("updatedAt"));
    }

    @Test
    public void testDeleteUser() {
        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .when()
            .delete("/users/2")
            .then()
            .statusCode(204)
            .extract()
            .response();

        Assert.assertEquals(response.getStatusCode(), 204);
    }

    @Test
    public void testDelayedResponse() {
        Response response = RestAssured.given()
            .header("x-api-key", API_KEY)
            .when()
            .get("/users?delay=1")
            .then()
            .statusCode(200)
            .extract()
            .response();

        Assert.assertEquals(response.jsonPath().getInt("page"), 1);
        Assert.assertNotNull(response.jsonPath().getList("data"));
        
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime >= 1000, "Response should take at least 1 second");
    }
}