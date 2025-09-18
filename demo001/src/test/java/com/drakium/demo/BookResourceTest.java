package com.drakium.demo;


import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;



import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

@QuarkusTest
public class BookResourceTest {

    @Test
    public void shouldGetAllBooks() {
        given()
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON).
        when()
                .get("/api/books").
        then()
                .statusCode(200)
                .body("size()", is(3));

    }

    @Test
    public void shouldCoundAllBooks() {
        given()
                .header(HttpHeaders.ACCEPT, MediaType.TEXT_PLAIN).
        when()
                .get("/api/books/count").
        then()
                .statusCode(200)
                .body(is("3"));
    }

    @Test
    public void shouldGetABook() {
        given()
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON)
                .pathParam("id", 2).
        when()
                .get("/api/books/{id}").
        then()
                .statusCode(200)
                .body("title", is("To Kill a Mockingbird"))
                .body("author", is("Harper Lee"))
                .body("yearOfPublication", is(1960))
                .body("genre", is("Fiction"));

    }
}
