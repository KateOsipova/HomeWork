package com.post;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TestPostFormData {
    private static Map<String, String> args;
    private static String data;
    private static Map<String, String> files;
    private static Map<String, String> form;
    private static Map<String, String> json;
    private static String url;

    @BeforeAll
    static void setup() {
        data = "";
        args = new HashMap<>();
        form = new HashMap<>();
        form.put("foo1", "bar1");
        form.put("foo2", "bar2");
        files = new HashMap<>();
        json = new HashMap<>();
        json.put("foo1", "bar1");
        json.put("foo2", "bar2");
        url = "https://postman-echo.com/post";
    }

    @Test
    public void whenPostData_thenStatus200() {

        given()
                .log()
                .body()
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .formParams(
                        Map.of(
                                "foo1", "bar1",
                                "foo2", "bar2"))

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

