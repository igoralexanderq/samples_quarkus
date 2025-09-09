package com.drakium.demo;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class Demo001Test {
    @Test
    void testHelloEndpoint() {
        given()
          .when().get("/C:/Program Files/Git/api/demo001")
          .then()
             .statusCode(200)
             .body(is("Hello RESTEasy"));
    }

}