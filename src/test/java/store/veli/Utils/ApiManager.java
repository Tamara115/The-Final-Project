package store.veli.Utils;


import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * Handles API requests using RestAssured
 *
 */

public class ApiManager {

    // Constructor-configures RestAssured base URI for API request.
    public ApiManager(String baseURI) {
        RestAssured.baseURI = baseURI;

    }

    // Sends GET request to given endpoint and returns response
    public static Response get(String endpoint) {
        return given()
                .log().all()
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

    }

}
