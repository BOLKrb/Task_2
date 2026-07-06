package ApiTests.OrderTests.GetOrdersTests;

import ApiTests.BaseTest.BaseCreateOrderTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GetOrderTests extends BaseCreateOrderTest {

    @Test
    @DisplayName("Get order as logged in user")
    @Description("Проверяет, что у авторизованного пользователя можно получить список заказов")
    public void createOrderAsLoggedUser() {
        Response response = sendGetUserOrdersRequestWithAuth(accessToken);
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Get order as logout user")
    @Description("Проверяет, что неавторизованного пользователя нельзя получить список заказов")
    public void createOrderAsLogoutUser() {
        Response response = sendGetUserOrdersRequestWithoutAuth();
        validateStatusCode401AndBody(response);
    }

    @Step("Отправка GET запроса на получение заказов пользователя с авторизацией")
    private Response sendGetUserOrdersRequestWithAuth(String accessToken) {
        return orderService.getUserOrderWithAuth(accessToken);
    }

    @Step("Отправка GET запроса на получение заказов пользователя без авторизации")
    private Response sendGetUserOrdersRequestWithoutAuth() {
        return orderService.getUserOrderWithoutAuth();
    }
}