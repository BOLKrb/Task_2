package ApiTests.UserTests.CreateUserTests;

import ApiTests.BaseTest.BaseTest;
import GSON.User.UserData;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CreateUserParametrizedTests extends BaseTest {

    @ParameterizedTest
    @CsvSource({
            "testbolk@yandex.ru, 123456, ''",
            "testbolk@yandex.ru, '', tester",
            "'', 123456, tester"
    })
    @DisplayName("Creating user without all required fields is not allowed")
    @Description("Проверяет, что нельзя создать пользователя без всех обязательных полей")
    public void createUserWithoutAllRequiredFields(String email, String password, String name) {
        userData = createUser(email, password, name);
        Response response = sendCreateUserRequest();
        validateStatusCode403AndBody(response);
    }

    @Step("Создание пользователя")
    private UserData createUser(String email, String password, String name) {
        return new UserData(email, password, name);
    }

    @Step("Отправка POST запроса на создание курьера")
    private Response sendCreateUserRequest() {
        return userService.createUser(userData);
    }
}
