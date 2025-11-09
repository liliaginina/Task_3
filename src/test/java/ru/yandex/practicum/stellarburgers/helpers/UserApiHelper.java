package ru.yandex.practicum.stellarburgers.helpers;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import ru.yandex.practicum.stellarburgers.utils.Constants;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApiHelper {

    private String accessToken;

    static {
        RestAssured.baseURI = Constants.API_BASE_URL;
    }

    @Step("Создание пользователя через API")
    public Response createUser(User user) {
        Map<String, String> body = new HashMap<>();
        body.put("email", user.getEmail());
        body.put("password", user.getPassword());
        body.put("name", user.getName());

        Response response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(Constants.REGISTER_ENDPOINT)
                .then()
                .extract()
                .response();

        if (response.statusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
        }

        return response;
    }

    @Step("Удаление пользователя через API")
    public Response deleteUser() {
        if (accessToken == null) {
            throw new IllegalStateException("Access token is null. User might not be created or logged in.");
        }

        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(Constants.USER_ENDPOINT)
                .then()
                .extract()
                .response();
    }

    @Step("Авторизация пользователя через API")
    public Response loginUser(String email, String password) {
        Map<String, String> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(Constants.LOGIN_ENDPOINT)
                .then()
                .extract()
                .response();

        if (response.statusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
        }

        return response;
    }

    public String getAccessToken() {
        return accessToken;
    }
}
