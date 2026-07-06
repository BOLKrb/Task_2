package Service;

import GSON.Ingredient.IngredientsList;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderService {

    public OrderService() {
    }

    // Создать заказ с авторизацией
    public Response createOrderWithAuth(String accessToken, IngredientsList ingredients) {
        return given()
                .header("Authorization", accessToken)
                .header("Content-Type", "application/json")
                .body(ingredients)
                .when()
                .post("/api/orders");
    }

    // Создать заказ без авторизации
    public Response createOrderWithoutAuth(IngredientsList ingredients) {
        return given()
                .header("Content-Type", "application/json")
                .body(ingredients)
                .when()
                .post("/api/orders");
    }

    // Получить заказы пользователя с авторизацией
    public Response getUserOrderWithAuth(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .when()
                .get("/api/orders");
    }

    // Получить заказы пользователя без авторизации
    public Response getUserOrderWithoutAuth() {
        return given()
                .when()
                .get("/api/orders");
    }
}
