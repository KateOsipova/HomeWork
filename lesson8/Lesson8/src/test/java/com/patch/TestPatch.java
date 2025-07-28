package com.patch;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestPatch {
    private static Map<String, String> args;
    private static String data;
    private static Map<String, String> files;
    private static Map<String, String> form;
    private static String json;
    private static String url;

    @BeforeAll
    static void setup() {
        args = new HashMap<>();
        data = "This is expected to be sent back as part of response body.";
        files = new HashMap<>();
        form = new HashMap<>();
        json = null;
        url = "https://postman-echo.com/patch";
    }

    @Test
    public void whenPatchData_thenStatus200() {
        given()
                .log()
                .body()
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")

                .when()
                .patch("https://postman-echo.com/patch")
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





