package ApiTests.UserTests.AuthorizationTests;

import ApiTests.BaseTest.BaseTest;
import GSON.User.UserCredentials;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class AuthorizationParametrizedTests extends BaseTest {

    @BeforeEach
    public void authSetUp() {
        userService.createUser(userData);
    }

    @ParameterizedTest
    @CsvSource({
            "testbolk@yandex.ru, 12345678",
            "faketestbolk@yandex.ru, 123456"
    })
    @DisplayName("User authorization without all required fields is not allowed")
    @Description("Проверяет, что нельзя авторизоваться c неправильными именем или паролем")
    public void authUserWithoutAllRequiredFields(String email, String password) {
        userCredentials = createCredentials(email, password);
        Response response = sendAuthUserRequest(userCredentials);
        validateStatusCode401AndBody(response);
    }

    @Step("Создать данные пользователя")
    private UserCredentials createCredentials(String email, String password) {
        return new UserCredentials(email, password);
    }

    @Step("Отправка POST запроса на авторизацию пользователя")
    private Response sendAuthUserRequest(UserCredentials credentials) {
        return userService.authUser(credentials);
    }
}
