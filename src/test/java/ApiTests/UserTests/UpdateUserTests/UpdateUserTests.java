package ApiTests.UserTests.UpdateUserTests;

import ApiTests.BaseTest.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class UpdateUserTests extends BaseTest {

    private String newEmail;

    private String newName;

    private String invalidAccessToken;

    @BeforeEach
    public void updateSetUp() {
        userService.createUser(userData);

        accessToken = userService.getUserAccessToken(userCredentials);

        refreshToken = userService.getUserRefreshToken(userCredentials);

        newName = userUpdate.getName();

        newEmail = userUpdate.getEmail();

        invalidAccessToken = "";
    }

    @Test
    @DisplayName("Change user")
    @Description("Проверяет, что залогиненного пользователя можно изменить")
    public void updateUserWithAuth() {
        Response response = sendUpdateUserRequest();
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Change user email")
    @Description("Проверяет, что у залогиненного пользователя можно изменить email")
    public void updateUserEmailWithAuth() {
        Response response = sendUpdateUserEmailRequest(accessToken, newEmail);
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Change user name")
    @Description("Проверяет, что у залогиненного пользователя можно изменить name")
    public void updateUserNameWithAuth() {
        Response response = sendUpdateUserNameRequest(accessToken, newName);
        validateStatusCode200AndBody(response);
    }

    @Test
    @DisplayName("Change logout user returns 401")
    @Description("Проверяет, что незалогиненного пользователя нельзя изменить")
    public void updateUserWithoutAuth() {
        accessToken = invalidAccessToken;

        Response response = sendUpdateUserRequest();
        validateStatusCode401AndBody(response);
    }

    @Test
    @DisplayName("Change logout email user returns 401")
    @Description("Проверяет, что у незалогиненного пользователя нельзя изменить email")
    public void updateUserEmailWithoutAuth() {
        Response response = sendUpdateUserNameRequest(invalidAccessToken, newEmail);
        validateStatusCode401AndBody(response);
    }

    @Test
    @DisplayName("Change logout name user returns 401")
    @Description("Проверяет, что у незалогиненного пользователя нельзя изменить name")
    public void updateUserNameWithoutAuth() {
        Response response = sendUpdateUserNameRequest(invalidAccessToken, newName);
        validateStatusCode401AndBody(response);
    }

    @Step("Отправка PATCH запроса на изменение пользователя")
    private Response sendUpdateUserRequest() {
        userData.setEmail(newEmail);
        userData.setName(newName);

        return userService.updateUser(accessToken, userUpdate);
    }

    @Step("Изменение email пользователя")
    public Response sendUpdateUserEmailRequest(String accessToken, String newEmail) {
        userData.setEmail(newEmail);

        return userService.updateUserEmail(accessToken, newEmail);

    }

    @Step("Изменение имени пользователя")
    public Response sendUpdateUserNameRequest(String accessToken, String newName) {
        userData.setName(newName);

        return userService.updateUserName(accessToken, newName);
    }
}
