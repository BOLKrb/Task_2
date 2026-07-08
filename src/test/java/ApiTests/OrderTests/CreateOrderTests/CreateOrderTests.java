package ApiTests.OrderTests.CreateOrderTests;

import ApiTests.BaseTest.BaseCreateOrderTest;
import GSON.Ingredient.IngredientsList;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;


public class CreateOrderTests extends BaseCreateOrderTest {

    // Этот тест проверяет и создание с авторизацией и с ингридиентами, по заданию они разные, но по факту разделить их как я понял нереально
    @Test
    @DisplayName("Creating order as logged in user")
    @Description("Проверяет, что авторизованный пользователь может создать заказ с ингридиентами")
    public void createOrderAsLoggedUser() {
        Response response = sendCreateOrderRequestWithAuth(accessToken, ingredientsList);
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Creating order as logout user")
    @Description("Проверяет, что неавторизованный пользователь может создать заказ")
    public void createOrderAsLogoutUser() {
        Response response = sendCreateOrderRequestWithoutAuth(ingredientsList);
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Creating order without ingredients returns 400")
    @Description("Проверяет, что можно нельзя создать заказ без ингридиентов")
    public void createOrderWithoutIngredients() {
        IngredientsList emptyList = new IngredientsList();

        Response response = sendCreateOrderRequestWithAuth(accessToken, emptyList);
        validateStatusCode400AndBody(response);
    }

    @Test
    @DisplayName("Creating order with invalid ingredients returns 500")
    @Description("Проверяет, что нельзя создать заказ с невалидными ингридиентами")
    public void createOrderWithInvalidIngredients() {
        IngredientsList wrongList = new IngredientsList();
        wrongList.setIngredients(Arrays.asList("!№;%0000000000000000000"));

        Response response = sendCreateOrderRequestWithAuth(accessToken, wrongList);
        validateStatusCode500AndBody(response);
    }

    @Step("Отправка POST запроса на создание заказа с авторизацией")
    private Response sendCreateOrderRequestWithAuth(String accessToken, IngredientsList ingredientsList) {
        return orderService.createOrderWithAuth(accessToken, ingredientsList);
    }

    @Step("Отправка POST запроса на создание заказа без авторизации")
    private Response sendCreateOrderRequestWithoutAuth(IngredientsList ingredientsList) {
        return orderService.createOrderWithoutAuth(ingredientsList);
    }
}
