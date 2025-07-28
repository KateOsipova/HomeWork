package com.post;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class TestPostRawText {
    private static Map<String, String> args;
    private static String data;
    private static Map<String, String> files;
    private static Map<String, String> form;
    private static String json;
    private static String url;

    @BeforeAll
    static void setup() {
        args = new HashMap<>();
        files = new HashMap<>();
        form = new HashMap<>();
        data = "{\n    \"test\": \"value\"\n}";
        json = null;
        url = "https://postman-echo.com/post";
    }

    @Test
    public void whenPostData_thenStatus200() {
        given()
                .log()
                .body()
                .contentType("text/plain")
                .body("{\n    \"test\": \"value\"\n}")

                .when()
                .post("https://postman-echo.com/post")
                .then()
                .log()
                .body()
                .statusCode(HttpStatus.SC_OK)
                .and()
                .body("args", equalTo(args))
                .and()
                .body("data", equalTo(data))
                .and()
                .body("files", equalTo(files))
                .and()
                .body("form", equalTo(form))
                .and()
                .body("json", equalTo(json))
                .and()
                .body("url", equalTo(url));
    }
}

