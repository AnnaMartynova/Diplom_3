package ru.clients;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import lombok.Getter;
import ru.stellarburgers.models.User;

import static io.restassured.RestAssured.given;

@Getter
public class UserClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    /**
     * -- GETTER --
     *  Получить сохраненный токен доступа
     *
     * @return accessToken или null, если пользователь не создан
     */
    private String accessToken;

    public UserClient() {
        RestAssured.baseURI = BASE_URL;
    }

    @Step("Создание пользователя через API: {user.email}")
    public Response createUser(User user) {
        Response response = given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(REGISTER_PATH);

        if (response.statusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
        }

        return response;
    }

    @Step("Авторизация пользователя через API: {user.email}")
    public Response loginUser(User user) {
        return given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(LOGIN_PATH);
    }

    @Step("Удаление пользователя через API с токеном: {accessToken}")
    public Response deleteUser(String accessToken) {
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", accessToken)
                .when()
                .delete(USER_PATH);
    }

    @Step("Удаление текущего пользователя через API")
    public Response deleteCurrentUser() {
        if (accessToken == null) {
            return null;
        }
        return deleteUser(accessToken);
    }

}