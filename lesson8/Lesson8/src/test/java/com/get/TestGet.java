package com.get;


import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

class TestGet {
    private static Map<String, String> args;
    private static String url;

    @BeforeAll
    static void setup() {
        args = new HashMap<>();
        args.put("foo1", "bar1");
        args.put("foo2", "bar2");
        url = "https://postman-echo.com/get?foo1=bar1&foo2=bar2";
    }

    @Test
    public void givenData_whenGetData_thenStatus200() {

        when()
                .get("https://postman-echo.com/get?foo1=bar1&foo2=bar2")
                .then()
                .log()
                .body()
                .statusCode(HttpStatus.SC_OK)
                .and()
                .body("args", equalTo(args))
                .and()
                .body("url", equalTo(url));
    }
}