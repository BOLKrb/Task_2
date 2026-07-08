package ApiTests.UserTests.CreateUserTests;

import ApiTests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CreateUserTests extends BaseTest {

    @Test
    @DisplayName("Creating user")
    @Description("Проверяет, что пользователя можно создать")
    public void createUser() {
        Response response = sendCreateUserRequest();
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Creating existing user")
    @Description("Проверяет, что нельзя создать уже существующего пользователя")
    public void createExistingUser() {
        Response response = sendCreateUserRequest();
        validateStatusCode200AndBody(response);

        Response secondResponse = sendCreateUserRequest();
        validateStatusCode403AndBody(secondResponse);
    }

    @Step("Отправка POST запроса на создание пользователя")
    private Response sendCreateUserRequest() {
        return userService.createUser(userData);
    }
}
