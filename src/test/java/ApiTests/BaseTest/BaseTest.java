package ApiTests.BaseTest;

import GSON.User.UserData;
import GSON.User.UserCredentials;
import GSON.User.UserUpdate;
import Service.OrderService;
import Service.UserService;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static org.hamcrest.Matchers.notNullValue;

public class BaseTest {

    protected UserData userData;
    protected UserCredentials userCredentials;
    protected UserUpdate userUpdate;

    protected UserService userService;
    protected OrderService orderService;

    protected String accessToken;
    protected String refreshToken;

    @BeforeEach
    public void baseSetUp() {
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";

        userService = new UserService();
        orderService = new OrderService();

        userData = new UserData("testbolk@yandex.ru", "123456", "tester");
        userCredentials = new UserCredentials("testbolk@yandex.ru", "123456");
        userUpdate = new UserUpdate("changedTestbolk@yandex.ru", "changedTester");
    }

    @AfterEach
    public void cleanUp() {
        try {
            if (accessToken == null) {
                accessToken = userService.getUserAccessToken(userCredentials);
            }
            userService.deleteUser(accessToken);
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }

    @Step("Проверка, что статус-код ответа = 200 и тело ответа не пустое")
    public void validateStatusCode200AndBody(Response response) {
        response.then().assertThat().statusCode(200).body(notNullValue());
    }

    @Step("Проверка, что статус-код ответа = 400 и тело ответа не пустое")
    public void validateStatusCode400AndBody(Response response) {
        response.then().assertThat().statusCode(400).body(notNullValue());
    }

    @Step("Проверка, что статус-код ответа = 401 и тело ответа не пустое")
    public void validateStatusCode401AndBody(Response response) {
        response.then().assertThat().statusCode(401).body(notNullValue());
    }

    @Step("Проверка, что статус-код ответа = 403 и тело ответа не пустое")
    public void validateStatusCode403AndBody(Response response) {
        response.then().assertThat().statusCode(403).body(notNullValue());
    }

    @Step("Проверка, что статус-код ответа = 500 и тело ответа не пустое")
    public void validateStatusCode500AndBody(Response response) {
        response.then().assertThat().statusCode(500).body(notNullValue());
    }
}
