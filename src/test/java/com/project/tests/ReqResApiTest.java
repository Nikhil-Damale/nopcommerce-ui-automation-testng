package com.project.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@Test(groups = {"API"})
public class ReqResApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Test
    public void createUser_post_shouldReturn201_andContainFields() {
        String body = "{\n" +
                "  \"name\": \"Alex Fletcher\",\n" +
                "  \"job\": \"QA Lead\"\n" +
                "}";

        Response resp = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/api/users")
                .then()
                .assertThat()
                .statusCode(201)
                .and()
                .body("name", equalTo("Alex Fletcher"))
                .body("job", equalTo("QA Lead"))
                .extract().response();

        // Assert id and createdAt exist
        Assert.assertNotNull(resp.jsonPath().getString("id"), "id should be present");
        Assert.assertNotNull(resp.jsonPath().getString("createdAt"), "createdAt should be present");
    }

    @Test
    public void getUser_user2_shouldReturn200_andJanet() {
        given()
          .when()
          .get("/api/users/2")
          .then()
          .assertThat()
          .statusCode(200)
          .and()
          .body("data.id", equalTo(2))
          .body("data.first_name", equalTo("Janet"));
    }
}
