package ApiTests.UserTests.AuthorizationTests;

import ApiTests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AuthorizationTests extends BaseTest {

    @BeforeEach
    public void authSetUp() {
        userService.createUser(userData);
    }

    @Test
    @DisplayName("Authorization user")
    @Description("Проверяет, что можно авторизоваться")
    public void authorizeUser() {
        Response response = sendAuthorizationUserRequest();
        validateStatusCode200AndBody(response);
    }

    @Step("Отправка POST запроса на авторизацию пользователя")
    private Response sendAuthorizationUserRequest() {
        return userService.authUser(userCredentials);
    }
}
