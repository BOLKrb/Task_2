package Service;

import GSON.User.UserData;
import GSON.User.UserCredentials;
import GSON.User.UserUpdate;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {

    public UserService() {
    }

    // Создать пользователя
    public Response createUser(UserData userData) {
        return given()
                .header("Content-Type", "application/json")
                .and()
                .body(userData)
                .when()
                .post("/api/auth/register");
    }

    // Авторизоваться за пользователя
    public Response authUser(UserCredentials credentials) {
        return given()
                .header("Content-Type", "application/json")
                .and()
                .body(credentials)
                .when()
                .post("/api/auth/login");
    }

    // Получить access токен
    public String getUserAccessToken(UserCredentials credentials) {
        Response response = authUser(credentials);
        return response.jsonPath().getString("accessToken");
    }

    // Получить refresh токен
    public String getUserRefreshToken(UserCredentials credentials) {
        Response response = authUser(credentials);
        return response.jsonPath().getString("refreshToken");
    }

    // Изменить пользователя
    public Response updateUser(String refreshToken, UserUpdate change) {
        return given()
                .header("Authorization", refreshToken)
                .and()
                .body(change)
                .when()
                .patch("/api/auth/user");
    }

    // Изменить email пользователя
    public Response updateUserEmail(String accessToken, String newEmail) {
        return given()
                .header("Authorization", accessToken)
                .header("Content-Type", "application/json")
                .and()
                .body("{ \"email\": \"" + newEmail + "\" }")
                .when()
                .patch("/api/auth/user");
    }

    // Изменить name пользователя
    public Response updateUserName(String accessToken, String newName) {
        return given()
                .header("Authorization", accessToken)
                .header("Content-Type", "application/json")
                .and()
                .body("{ \"name\": \"" + newName + "\" }")
                .when()
                .patch("/api/auth/user");
    }

    // Удалить пользователя
    public void deleteUser(String bearerToken) {
        given()
                .header("Authorization", bearerToken)
                .when()
                .delete("/api/auth/user");
    }
}
